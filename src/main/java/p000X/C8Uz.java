package p000X;

import com.google.common.collect.ImmutableMap;

/* renamed from: X.8Uz */
/* loaded from: classes5.dex */
public final class C8Uz {
    public final ImmutableMap A00;
    public final C1Ae A01;

    public C8Uz(C1Ae c1Ae) {
        this.A01 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        Object objA09 = AbstractC272018e.A09(interfaceC76673fl, 68097);
        Object objA092 = AbstractC272018e.A09(interfaceC76673fl, 68096);
        Object objA093 = AbstractC272018e.A09(interfaceC76673fl, 82820);
        Object objA094 = AbstractC272018e.A09(interfaceC76673fl, 66736);
        Object objA095 = AbstractC272018e.A09(interfaceC76673fl, 67070);
        Object objA096 = AbstractC272018e.A09(interfaceC76673fl, 67773);
        Object objA097 = AbstractC272018e.A09(interfaceC76673fl, 68323);
        Object objA098 = AbstractC272018e.A09(interfaceC76673fl, 67525);
        Object objA099 = AbstractC272018e.A09(interfaceC76673fl, 67524);
        Object objA0910 = AbstractC272018e.A09(interfaceC76673fl, 68003);
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        builder.put("page_saved_replies_nux", objA09);
        builder.put("page_faq_nux", objA092);
        builder.put("avatar_nux", objA093);
        builder.put("threads_xma_nux", objA095);
        builder.put("ai_bot_nux", objA096);
        builder.put("shared_album_nux", objA094);
        builder.put("instant_games_nux", objA097);
        builder.put("emoji_pong_nux", objA098);
        builder.put("emoji_pong_challenge_nux", objA099);
        builder.put("magic_mod_nux", objA0910);
        this.A00 = builder.build();
    }
}
