package p000X;

/* renamed from: X.9io, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202349io {
    public static final EnumC198459Zb A00(EnumC143496nE enumC143496nE, String str) {
        C24750yX.A0G(str, 0);
        if (enumC143496nE != null) {
            switch (enumC143496nE.ordinal()) {
                case 1:
                    return EnumC198459Zb.AVATAR;
                case 2:
                    return EnumC198459Zb.AVATAR_AI_GENERATED;
                case 3:
                    return EnumC198459Zb.AVATAR_STUDIO;
                case 4:
                    return str.equals("1107390527603029") ? EnumC198459Zb.CUTOUT_STICKER : EnumC198459Zb.CUSTOM;
                case 6:
                    return EnumC198459Zb.PAIR_AI_GENERATED;
                case 7:
                    return EnumC198459Zb.REGULAR;
            }
        }
        return null;
    }
}
