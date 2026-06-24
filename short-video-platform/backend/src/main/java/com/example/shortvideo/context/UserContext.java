package com.example.shortvideo.context;

import com.example.shortvideo.vo.LoginUserVO;

public class UserContext {
    private static final ThreadLocal<LoginUserVO> HOLDER = new ThreadLocal<>();

    public static void set(LoginUserVO user) {
        HOLDER.set(user);
    }

    public static LoginUserVO get() {
        return HOLDER.get();
    }

    public static Long getUserId() {
        LoginUserVO user = HOLDER.get();
        return user == null ? null : user.getId();
    }

    public static void clear() {
        HOLDER.remove();
    }
}
