package p000X;

import android.content.Context;
import android.os.Build;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/* renamed from: X.0pk */
/* loaded from: classes.dex */
public final class C20390pk {
    public final char A00;
    public final char A01;
    public final char A02;
    public final char A03;
    public final char A04;
    public final Context A05;
    public final boolean A06;
    public final boolean A07;
    public final File A08;

    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C20390pk A00(Context context, C0v3 c0v3, File file, boolean z) {
        boolean zA00;
        if (file == null) {
            return new C20390pk();
        }
        if (C20590qA.A03 == null) {
            C20590qA.A00(c0v3);
        }
        C20380pj c20380pj = new C20380pj(AnonymousClass001.A0F(file, "state.txt"));
        File fileA0F = AnonymousClass001.A0F(file, "native_state.txt");
        File fileA0F2 = AnonymousClass001.A0F(file, "anr_state.txt");
        char cA09 = c20380pj.A09();
        char cA00 = AbstractC20340pf.A00(fileA0F);
        char cA002 = AbstractC20340pf.A00(fileA0F2);
        char cA08 = c20380pj.A08();
        boolean zA002 = AbstractC20400pl.A00(cA08);
        if (!AbstractC20400pl.A01(EnumC20410pm.JAVA, cA09)) {
            EnumC20410pm enumC20410pm = EnumC20410pm.ANR;
            zA00 = (AbstractC20400pl.A01(enumC20410pm, cA09) || AbstractC20400pl.A01(EnumC20410pm.NATIVE, cA00) || AbstractC20400pl.A01(enumC20410pm, cA002) || cA08 != C0a6.A00(C0RG.A01) || !c20380pj.A0K().contains(AnonymousClass001.A0X(AbstractC12450a4.A01))) ? zA002 : false;
        }
        if (z && !zA00) {
            int iA0B = c20380pj.A0B();
            C20590qA c20590qA = C20590qA.A03;
            if (c20590qA == null) {
                throw AnonymousClass001.A0P("Did you call PreviousSessionHelper.init?");
            }
            zA00 |= AbstractC20460pr.A00(context, iA0B, c20590qA.A01());
        }
        return new C20390pk(context, file, c20380pj.A09(), AbstractC20340pf.A00(fileA0F), AbstractC20340pf.A00(fileA0F2), cA08, zA00);
    }

    public boolean A05() {
        char c = this.A03;
        if (AbstractC20400pl.A01(EnumC20410pm.JAVA, c)) {
            return false;
        }
        EnumC20410pm enumC20410pm = EnumC20410pm.ANR;
        if (AbstractC20400pl.A01(enumC20410pm, c)) {
            return false;
        }
        return (AbstractC20400pl.A01(EnumC20410pm.NATIVE, this.A04) || AbstractC20400pl.A01(enumC20410pm, this.A00)) ? false : true;
    }

    public static C20390pk A01(C0v3 c0v3, boolean z) {
        return c0v3 == null ? new C20390pk() : A00(null, c0v3, c0v3.A03(c0v3.A07), z);
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A02() {
        StringBuilder sbA0k;
        String strA00;
        Context context;
        C04g c04gA00;
        File file = this.A08;
        if (file == null || !this.A07) {
            return "";
        }
        char c = this.A01;
        if (AbstractC20400pl.A01(EnumC20410pm.JAVA, c)) {
            File fileA0F = AnonymousClass001.A0F(file, "critical_suppl_java_detect_prop.txt");
            if (fileA0F.exists()) {
                Properties properties = new Properties();
                try {
                    FileInputStream fileInputStream = new FileInputStream(fileA0F);
                    try {
                        properties.load(fileInputStream);
                        String property = properties.getProperty("java_cause");
                        if (property != null && property.contains("OutOfMemoryError")) {
                            String strA0Z = AbstractC10760Rg.A0Z(this.A06 ? "fg_" : "bg_", "oom");
                            fileInputStream.close();
                            return strA0Z;
                        }
                        fileInputStream.close();
                    } finally {
                    }
                } catch (IOException e) {
                    AbstractC23000uN.A00().C3q("PrevSessAppDeathFromDir", e, null);
                }
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append(this.A06 ? "fg_" : "bg_");
            strA00 = "java";
        } else if (A03()) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append(this.A06 ? "fg_" : "bg_");
            strA00 = "anr";
        } else if (AbstractC20400pl.A01(EnumC20410pm.NATIVE, c)) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append(this.A06 ? "fg_" : "bg_");
            strA00 = "native";
        } else {
            boolean zA05 = A05();
            sbA0k = AnonymousClass001.A0k();
            if (zA05) {
                sbA0k.append(this.A06 ? "fg_" : "bg_");
                if (Build.VERSION.SDK_INT < 30 || (context = this.A05) == null) {
                    strA00 = "unexplained";
                } else {
                    C20590qA c20590qA = C20590qA.A03;
                    if (c20590qA == null) {
                        throw AnonymousClass001.A0P("Did you call PreviousSessionHelper.init?");
                    }
                    int iA01 = c20590qA.A01();
                    if (iA01 > 0 && (c04gA00 = C04g.A00(context, iA01, false)) != null) {
                        strA00 = C04h.A00(c04gA00.A03(), c04gA00.A04());
                    }
                }
            } else {
                sbA0k.append(this.A03);
                sbA0k.append("_");
                sbA0k.append(this.A04);
                sbA0k.append("_");
                sbA0k.append(this.A00);
                strA00 = "_null";
            }
        }
        return AnonymousClass001.A0e(strA00, sbA0k);
    }

    public boolean A03() {
        char c = this.A03;
        EnumC20410pm enumC20410pm = EnumC20410pm.ANR;
        if (AbstractC20400pl.A01(enumC20410pm, c)) {
            if (!AbstractC20400pl.A01(EnumC20410pm.NATIVE, this.A04)) {
                return true;
            }
        }
        return AbstractC20400pl.A01(enumC20410pm, this.A00);
    }

    public boolean A04() {
        char c = this.A01;
        if (AbstractC20400pl.A01(EnumC20410pm.JAVA, c) || AbstractC20400pl.A01(EnumC20410pm.NATIVE, c) || A03()) {
            return true;
        }
        return this.A06 && A05();
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x006f A[PHI: r6
      0x006f: PHI (r6v2 char) = (r6v1 char), (r6v0 char), (r6v0 char) binds: [B:70:0x006d, B:65:0x0063, B:63:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C20390pk(Context context, File file, char c, char c2, char c3, char c4, boolean z) {
        this.A07 = true;
        this.A05 = context;
        this.A08 = file;
        this.A03 = c;
        this.A04 = c2;
        this.A00 = c3;
        char c5 = EnumC20420pn.A0Z.mSymbol;
        if (c2 == c5 || c2 == EnumC20420pn.A0A.mSymbol) {
            c2 = c3;
            if (c3 != c5 && c3 != EnumC20420pn.A0A.mSymbol) {
                c = c2;
            }
        } else if ((c2 != EnumC20420pn.A0a.mSymbol || c != EnumC20420pn.A0B.mSymbol) && ((c != EnumC20420pn.A02.mSymbol && c != EnumC20420pn.A03.mSymbol && c != EnumC20420pn.A01.mSymbol && c != EnumC20420pn.A06.mSymbol && c != EnumC20420pn.A05.mSymbol && c != EnumC20420pn.A07.mSymbol && c != EnumC20420pn.A04.mSymbol && c != EnumC20420pn.A0B.mSymbol) || c2 != EnumC20420pn.A08.mSymbol)) {
        }
        this.A01 = c;
        this.A02 = c4;
        this.A06 = z;
    }

    @NeverInline
    public C20390pk() {
        this.A07 = false;
        this.A05 = null;
        this.A08 = null;
        this.A03 = (char) 0;
        this.A04 = (char) 0;
        this.A00 = (char) 0;
        this.A01 = (char) 0;
        this.A02 = (char) 0;
        this.A06 = false;
    }
}
