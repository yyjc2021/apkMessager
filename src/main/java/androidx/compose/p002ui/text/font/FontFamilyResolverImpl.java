package androidx.compose.p002ui.text.font;

import android.graphics.Typeface;
import kotlin.jvm.functions.Function1;
import p000X.AnonymousClass001;
import p000X.C0SS;
import p000X.C24750yX;
import p000X.C48686NKj;
import p000X.C57320SlJ;
import p000X.C57426Sn5;
import p000X.C58350TBc;
import p000X.C58749Tc1;
import p000X.C59566TsV;
import p000X.InterfaceC21865Abk;
import p000X.InterfaceC60169UBz;
import p000X.S8D;
import p000X.S8E;
import p000X.T8Z;
import p000X.U6H;
import p000X.UBF;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class FontFamilyResolverImpl implements U6H {
    public C48686NKj A00;
    public InterfaceC21865Abk A01;
    public UBF A02;
    public C58350TBc A03;
    public Function1 A04;

    public static final InterfaceC60169UBz A00(FontFamilyResolverImpl fontFamilyResolverImpl, C57320SlJ c57320SlJ) {
        Typeface typefaceCreate;
        Typeface typefaceCreate2;
        InterfaceC60169UBz interfaceC60169UBz;
        C58350TBc c58350TBc = fontFamilyResolverImpl.A03;
        C57426Sn5 c57426Sn5 = c58350TBc.A01;
        synchronized (c57426Sn5) {
            C0SS c0ss = c58350TBc.A00;
            InterfaceC60169UBz interfaceC60169UBz2 = (InterfaceC60169UBz) c0ss.A03(c57320SlJ);
            if (interfaceC60169UBz2 != null) {
                boolean z = ((C58749Tc1) interfaceC60169UBz2).A01;
                interfaceC60169UBz = interfaceC60169UBz2;
                if (!z) {
                    c0ss.A04(c57320SlJ);
                }
            }
            try {
                T8Z t8z = c57320SlJ.A02;
                if (t8z == null || (t8z instanceof S8E)) {
                    C59566TsV c59566TsV = c57320SlJ.A03;
                    int i = c57320SlJ.A00;
                    typefaceCreate = (i == 0 && C24750yX.areEqual(c59566TsV, C59566TsV.A04)) ? Typeface.DEFAULT : Typeface.create(Typeface.DEFAULT, c59566TsV.A00, AnonymousClass001.A1P(i, 1));
                } else {
                    if (!(t8z instanceof S8D)) {
                        throw AnonymousClass001.A0P("Could not load font");
                    }
                    C59566TsV c59566TsV2 = c57320SlJ.A03;
                    int i2 = c57320SlJ.A00;
                    String str = ((S8D) t8z).A01;
                    if (i2 != 0 || !C24750yX.areEqual(c59566TsV2, C59566TsV.A04)) {
                        if (str == null) {
                            typefaceCreate2 = Typeface.DEFAULT;
                        }
                        typefaceCreate = Typeface.create(typefaceCreate2, c59566TsV2.A00, AnonymousClass001.A1P(i2, 1));
                    } else if (str == null || str.length() == 0) {
                        typefaceCreate = Typeface.DEFAULT;
                    }
                    typefaceCreate2 = Typeface.create(str, 0);
                    typefaceCreate = Typeface.create(typefaceCreate2, c59566TsV2.A00, AnonymousClass001.A1P(i2, 1));
                }
                C58749Tc1 c58749Tc1 = new C58749Tc1();
                c58749Tc1.A00 = typefaceCreate;
                c58749Tc1.A01 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (c57426Sn5) {
                    interfaceC60169UBz = c58749Tc1;
                    if (c0ss.A03(c57320SlJ) == null) {
                        boolean z2 = c58749Tc1.A01;
                        interfaceC60169UBz = c58749Tc1;
                        if (z2) {
                            c0ss.A05(c57320SlJ, c58749Tc1);
                            interfaceC60169UBz = c58749Tc1;
                        }
                    }
                }
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
        return interfaceC60169UBz;
    }
}
