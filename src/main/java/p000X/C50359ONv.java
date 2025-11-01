package p000X;

import java.io.File;
import java.nio.charset.Charset;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.ONv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50359ONv extends C0RQ implements Function0 {
    public static final C50359ONv A00 = new C50359ONv();

    public C50359ONv() {
        super(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0AK] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Object objA0u;
        C0K4 c0k4 = AbstractC47563MkT.A01;
        try {
            objA0u = AnonymousClass001.A0t();
            File[] fileArrListFiles = AnonymousClass001.A0G(AnonymousClass000.A00(91)).listFiles(O67.A00);
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    C24750yX.A0C(name);
                    Integer.parseInt(AbstractC18130li.A0D("cpu", name));
                    File fileA0F = AnonymousClass001.A0F(file, "cpufreq/cpuinfo_min_freq");
                    File fileA0F2 = AnonymousClass001.A0F(file, "cpufreq/cpuinfo_max_freq");
                    Charset charset = AnonymousClass062.A05;
                    String strA0r = AbstractC93744aC.A0r(C0KJ.A00(fileA0F, charset));
                    String strA0r2 = AbstractC93744aC.A0r(C0KJ.A00(fileA0F2, charset));
                    C24750yX.A0J(strA0r, strA0r2);
                    MOZ moz = new MOZ();
                    moz.A00 = strA0r2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    objA0u.add(moz);
                }
            }
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        return C0AW.A00(objA0u) == null ? objA0u : C17700kr.A00;
    }
}
