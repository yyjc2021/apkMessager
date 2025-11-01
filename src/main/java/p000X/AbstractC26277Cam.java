package p000X;

/* renamed from: X.Cam, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26277Cam {
    public static final String A00(EnumC28021Bz enumC28021Bz) {
        if (enumC28021Bz == null) {
            return null;
        }
        String strA03 = AbstractC70593Md.A03(enumC28021Bz);
        return AbstractC18140lj.A0d(strA03, "meta_ai_", false) ? strA03 : AbstractC10760Rg.A0Z("meta_ai_", strA03);
    }
}
