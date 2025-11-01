package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* loaded from: classes8.dex */
public abstract class JK5 {
    public static final ImmutableList A00;
    public static final ImmutableList A01;
    public static final ImmutableList A02;
    public static final ImmutableList A03;
    public static final ImmutableList A04;
    public static final ImmutableList A05;
    public static final ImmutableList A06;
    public static final ImmutableMap A07;
    public static final ImmutableMap A08;

    static {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        EnumC39902Iwl enumC39902Iwl = EnumC39902Iwl.ANIMATION;
        C9YX c9yx = C9YX.A09;
        C9YX c9yx2 = C9YX.A02;
        builder.put(enumC39902Iwl, ImmutableList.m412of((Object) c9yx, (Object) c9yx2));
        EnumC39902Iwl enumC39902Iwl2 = EnumC39902Iwl.GIF_FOR_AR_PLATFORM;
        AbstractC36436HSr.A1S(builder, c9yx, enumC39902Iwl2);
        EnumC39902Iwl enumC39902Iwl3 = EnumC39902Iwl.STICKER;
        C9YX c9yx3 = C9YX.A03;
        C9YX c9yx4 = C9YX.A07;
        builder.put(enumC39902Iwl3, ImmutableList.m414of((Object) c9yx3, (Object) c9yx4, (Object) c9yx, (Object) c9yx2));
        EnumC39902Iwl enumC39902Iwl4 = EnumC39902Iwl.GENERATED_STICKER;
        builder.put(enumC39902Iwl4, ImmutableList.m413of((Object) c9yx3, (Object) c9yx4, (Object) c9yx));
        AbstractC36436HSr.A1S(builder, c9yx2, EnumC39902Iwl.GIF_STICKER_FROM_GIPHY);
        EnumC39902Iwl enumC39902Iwl5 = EnumC39902Iwl.GIF_KEYBOARD_TINCAN;
        AbstractC36436HSr.A1S(builder, c9yx2, enumC39902Iwl5);
        EnumC39902Iwl enumC39902Iwl6 = EnumC39902Iwl.GIF_SUPPORTED_IN_E2EE;
        builder.put(enumC39902Iwl6, ImmutableList.m412of((Object) c9yx, (Object) c9yx2));
        EnumC39902Iwl enumC39902Iwl7 = EnumC39902Iwl.AVATAR_STICKER;
        A07 = ECF.A16(builder, enumC39902Iwl7, ImmutableList.m414of((Object) c9yx3, (Object) c9yx4, (Object) c9yx, (Object) c9yx2));
        ImmutableMap.Builder builder2 = new ImmutableMap.Builder(4);
        C9YX c9yx5 = C9YX.A06;
        AbstractC36436HSr.A1S(builder2, c9yx5, enumC39902Iwl);
        builder2.put(enumC39902Iwl3, ImmutableList.m414of((Object) c9yx3, (Object) c9yx4, (Object) c9yx, (Object) c9yx2));
        builder2.put(enumC39902Iwl4, ImmutableList.m413of((Object) c9yx3, (Object) c9yx4, (Object) c9yx));
        AbstractC36436HSr.A1S(builder2, c9yx5, enumC39902Iwl2);
        AbstractC36436HSr.A1S(builder2, c9yx5, enumC39902Iwl5);
        AbstractC36436HSr.A1S(builder2, c9yx5, enumC39902Iwl6);
        A08 = ECF.A16(builder2, enumC39902Iwl7, ImmutableList.m414of((Object) c9yx3, (Object) c9yx4, (Object) c9yx, (Object) c9yx2));
        A00 = ImmutableList.m412of((Object) c9yx3, (Object) c9yx4);
        C9YS c9ys = C9YS.A03;
        A03 = ImmutableList.m411of((Object) c9ys);
        A05 = ImmutableList.m411of((Object) c9ys);
        A04 = ImmutableList.m411of((Object) C9YS.A02);
        C9YS c9ys2 = C9YS.A04;
        A06 = ImmutableList.m411of((Object) c9ys2);
        A01 = ImmutableList.m411of((Object) c9ys2);
        A02 = ImmutableList.m411of((Object) c9ys2);
    }
}
