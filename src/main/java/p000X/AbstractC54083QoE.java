package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.QoE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54083QoE {
    public static InterfaceC55873RrS A00(Context context, InterfaceC55716RnH interfaceC55716RnH, C53917Qif c53917Qif, InterfaceC55724RnP interfaceC55724RnP, InterfaceC56077RvR interfaceC56077RvR, InterfaceC55875RrU interfaceC55875RrU, InterfaceC55726RnR interfaceC55726RnR, InterfaceC55877RrW interfaceC55877RrW, InterfaceC55918RsM interfaceC55918RsM, QZ6 qz6, InterfaceC55735Rna interfaceC55735Rna, ExecutorService executorService) {
        try {
            return new QNK(null, executorService).A00(new C54557RAs(context, interfaceC55716RnH, c53917Qif, interfaceC55724RnP, null, A05(interfaceC56077RvR, qz6), interfaceC56077RvR, interfaceC55875RrU, interfaceC55726RnR, A09(null, interfaceC55877RrW, qz6), interfaceC55918RsM, qz6, interfaceC55735Rna));
        } catch (Throwable th) {
            C18960nH.A0H("TranscodeUtil", "Throwable", th);
            th.getMessage();
            InterfaceC55970RtT interfaceC55970RtT = qz6.A0B;
            if (interfaceC55970RtT != null) {
                interfaceC55970RtT.C3p(new C53926Qj3(), new C52313PkT(th));
            }
            return new C54541RAc();
        }
    }

    public static InterfaceC55873RrS A01(Context context, InterfaceC55716RnH interfaceC55716RnH, C53917Qif c53917Qif, InterfaceC55724RnP interfaceC55724RnP, InterfaceC56077RvR interfaceC56077RvR, InterfaceC55875RrU interfaceC55875RrU, InterfaceC55726RnR interfaceC55726RnR, InterfaceC55877RrW interfaceC55877RrW, InterfaceC55918RsM interfaceC55918RsM, QZ6 qz6, InterfaceC55735Rna interfaceC55735Rna, ExecutorService executorService) {
        try {
            return new QNK(null, executorService).A00(new C54557RAs(context, interfaceC55716RnH, c53917Qif, interfaceC55724RnP, null, A05(interfaceC56077RvR, qz6), interfaceC56077RvR, interfaceC55875RrU, interfaceC55726RnR, A09(null, interfaceC55877RrW, qz6), interfaceC55918RsM, qz6, interfaceC55735Rna));
        } catch (Throwable th) {
            C18960nH.A0H("TranscodeUtil", "Throwable", th);
            th.getMessage();
            InterfaceC55970RtT interfaceC55970RtT = qz6.A0B;
            if (interfaceC55970RtT != null) {
                interfaceC55970RtT.C3p(new C53926Qj3(), new C52313PkT(th));
            }
            return new C54541RAc();
        }
    }

    public static final InterfaceC55873RrS A02(C52726PsK c52726PsK) {
        try {
            QZ6 qz6 = c52726PsK.A0C;
            InterfaceC56077RvR interfaceC56077RvR = c52726PsK.A06;
            C53733QZw c53733QZwA05 = A05(interfaceC56077RvR, qz6);
            Context context = c52726PsK.A00;
            InterfaceC55918RsM interfaceC55918RsM = c52726PsK.A0A;
            InterfaceC55726RnR interfaceC55726RnR = c52726PsK.A08;
            InterfaceC55877RrW interfaceC55877RrWA09 = A09(null, c52726PsK.A09, qz6);
            InterfaceC55735Rna interfaceC55735Rna = c52726PsK.A0D;
            InterfaceC55724RnP interfaceC55724RnP = c52726PsK.A04;
            C54070Qnh c54070Qnh = c52726PsK.A05;
            InterfaceC55875RrU interfaceC55875RrU = c52726PsK.A07;
            return new QNK(null, c52726PsK.A0E).A00(new C54557RAs(context, c52726PsK.A02, c52726PsK.A03, interfaceC55724RnP, c54070Qnh, c53733QZwA05, interfaceC56077RvR, interfaceC55875RrU, interfaceC55726RnR, interfaceC55877RrWA09, interfaceC55918RsM, qz6, interfaceC55735Rna));
        } catch (Throwable th) {
            C18960nH.A0H("TranscodeUtil", "Throwable", th);
            th.getMessage();
            InterfaceC55970RtT interfaceC55970RtT = c52726PsK.A0C.A0B;
            if (interfaceC55970RtT != null) {
                interfaceC55970RtT.C3p(new C53926Qj3(), new C52313PkT(th));
            }
            return new C54541RAc();
        }
    }

    public static final C53733QZw A03(Context context, Uri uri, boolean z) {
        AbstractC54086QoK.A09(uri.getPath() != null, AnonymousClass001.A0Z(uri, "Path cannot be null contentUri: ", AnonymousClass001.A0k()));
        if (AbstractC18140lj.A0d(C7VD.A00(AnonymousClass001.A0G(uri.getPath()).getPath(), "video/mp4", false), "video", false)) {
            try {
                return new C54552RAn(context, z, false).AT2(uri);
            } catch (IOException | RuntimeException unused) {
                return null;
            }
        }
        AbstractC54086QoK.A09(uri.getPath() != null, AbstractC36438HSt.A0y(uri, "Path cannot be null contentUri: ").toString());
        try {
            return new C54549RAk().AT2(uri);
        } catch (IOException unused2) {
            return null;
        }
    }

    public static final C53733QZw A04(Context context, String str, boolean z) {
        if (str == null) {
            return null;
        }
        try {
            return A03(context, AbstractC93734aB.A0F(str), z);
        } catch (Exception e) {
            C18960nH.A0K("TranscodeUtil", "Exception in extractVideoMetadata for filePath: %s", e, str);
            return null;
        }
    }

    public static final C53733QZw A05(InterfaceC56077RvR interfaceC56077RvR, QZ6 qz6) {
        C53733QZw c53733QZwA00;
        boolean zA0Q = C24750yX.A0Q(0, qz6, interfaceC56077RvR);
        C54044Qmv c54044Qmv = qz6.A0C;
        if (c54044Qmv != null) {
            C54549RAk c54549RAk = new C54549RAk();
            QSX qsx = qz6.A0E;
            c53733QZwA00 = AbstractC53803QbZ.A00(c54549RAk, interfaceC56077RvR, c54044Qmv, zA0Q, false, false, qsx.A2I(), qsx.A1t());
        } else {
            File file = qz6.A0G;
            if (file == null) {
                throw AnonymousClass001.A0L("unable to extract MediaMetadata without MediaComposition or input file");
            }
            c53733QZwA00 = InterfaceC56077RvR.A00(interfaceC56077RvR, file);
        }
        C24750yX.A0F(c53733QZwA00);
        return c53733QZwA00;
    }

    public static final C53734QZx A06(Context context, File file, String str, int i, int i2, boolean z, boolean z2) {
        C53734QZx c53734QZxA00 = Q8Z.A00(context, file, z);
        if (c53734QZxA00 == null) {
            return null;
        }
        if (z2) {
            c53734QZxA00.A0B = 0;
        }
        c53734QZxA00.A0C = i;
        c53734QZxA00.A0A = i2;
        c53734QZxA00.A0O = true;
        c53734QZxA00.A03 = 5;
        c53734QZxA00.A01 = i;
        c53734QZxA00.A04 = i;
        if (str != null) {
            c53734QZxA00.A0G = Q8M.A00(str);
        }
        c53734QZxA00.A0L = null;
        return c53734QZxA00;
    }

    public static /* synthetic */ C54539RAa A07(Context context, InterfaceC55716RnH interfaceC55716RnH, InterfaceC55724RnP interfaceC55724RnP, InterfaceC55875RrU interfaceC55875RrU, InterfaceC55726RnR interfaceC55726RnR, InterfaceC55877RrW interfaceC55877RrW, InterfaceC55918RsM interfaceC55918RsM, InterfaceC55825RqL interfaceC55825RqL, QZ6 qz6, InterfaceC55735Rna interfaceC55735Rna, File file, ExecutorService executorService, int i) {
        InterfaceC55735Rna c54584RBt = interfaceC55735Rna;
        InterfaceC55724RnP c54548RAj = interfaceC55724RnP;
        if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            c54548RAj = new C54548RAj();
        }
        C53917Qif c53917Qif = new C53917Qif();
        C24750yX.A0G(context, 1);
        AbstractC22363AkO.A0u(3, interfaceC55875RrU, executorService, interfaceC55918RsM, interfaceC55726RnR);
        AbstractC165617oR.A1U(interfaceC55877RrW, 7, interfaceC55825RqL);
        AbstractC93764aE.A15(file, c54548RAj, interfaceC55716RnH);
        if (interfaceC55735Rna == null) {
            c54584RBt = new C54584RBt(new QYO(), interfaceC55825RqL);
        }
        return new QNK(null, executorService).A00(new C54556RAr(context, interfaceC55716RnH, c53917Qif, c54548RAj, null, new C54551RAm(context, qz6.A0E.A24()), interfaceC55875RrU, interfaceC55726RnR, A09(null, interfaceC55877RrW, qz6), interfaceC55918RsM, new C54583RBs(), qz6, c54584RBt, file));
    }

    public static final C53778Qax A08(PfR pfR, List list) {
        C53936QjG c53936QjG = new C53936QjG(pfR, 0L);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c53936QjG.A03(new C53897QiD((File) it.next()).A00());
        }
        return new C53778Qax(c53936QjG);
    }

    public static final InterfaceC55877RrW A09(InterfaceC56181RxL interfaceC56181RxL, InterfaceC55877RrW interfaceC55877RrW, QZ6 qz6) {
        C24750yX.A0I(qz6, interfaceC55877RrW);
        if (qz6.A0L) {
            return (interfaceC56181RxL == null || !(interfaceC55877RrW instanceof RBC)) ? interfaceC55877RrW : interfaceC56181RxL;
        }
        if (!A0C(qz6)) {
            if (interfaceC56181RxL == null) {
                if (!interfaceC55877RrW.ADl()) {
                    return new RBC();
                }
            }
        }
        AbstractC54086QoK.A09(interfaceC55877RrW.ADj(), "Incompatible MediaExtractor for pass through");
    }

    public static /* synthetic */ C53903QiJ A0A(Context context, Bitmap.CompressFormat compressFormat, InterfaceC56076RvQ interfaceC56076RvQ, InterfaceC56077RvR interfaceC56077RvR, InterfaceC55875RrU interfaceC55875RrU, InterfaceC55726RnR interfaceC55726RnR, InterfaceC55877RrW interfaceC55877RrW, InterfaceC55918RsM interfaceC55918RsM, InterfaceC55825RqL interfaceC55825RqL, QZ6 qz6, QJA qja, String str, int i, int i2) {
        QJA qja2 = qja;
        String str2 = str;
        int i3 = i;
        if ((i2 & 32) != 0) {
            i3 = 85;
        }
        if ((i2 & 64) != 0) {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        if ((i2 & 128) != 0) {
            interfaceC55875RrU = new C54559RAu();
        }
        if ((i2 & 256) != 0) {
            qja2 = null;
        }
        if ((i2 & 512) != 0) {
            interfaceC55877RrW = new RBC();
        }
        C53917Qif c53917Qif = new C53917Qif();
        if ((i2 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            interfaceC56076RvQ = null;
        }
        if ((i2 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
            str2 = null;
        }
        if ((i2 & 65536) != 0) {
            interfaceC56077RvR = new C54552RAn(context, false, false);
        }
        C24750yX.A0G(interfaceC55825RqL, 1);
        AbstractC22360AkL.A1P(compressFormat, interfaceC55875RrU);
        C24750yX.A0G(interfaceC56077RvR, 16);
        QYO qyo = new QYO();
        C54014Qlp c54014Qlp = str2 != null ? new C54014Qlp(interfaceC56076RvQ, str2, C18P.A0i(), null) : null;
        C54584RBt c54584RBt = new C54584RBt(qyo, interfaceC55825RqL);
        if (interfaceC55726RnR == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (interfaceC55877RrW == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C53926Qj3 c53926Qj3 = new C53926Qj3();
        if (context == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C53903QiJ c53903QiJ = new C53903QiJ();
        c53903QiJ.A0E = c54584RBt;
        c53903QiJ.A08 = interfaceC55726RnR;
        c53903QiJ.A05 = interfaceC56077RvR;
        c53903QiJ.A09 = interfaceC55877RrW;
        c53903QiJ.A0D = qz6;
        c53903QiJ.A03 = c53917Qif;
        c53903QiJ.A06 = c53926Qj3;
        c53903QiJ.A02 = compressFormat;
        c53903QiJ.A00 = i3;
        c53903QiJ.A07 = interfaceC55875RrU;
        c53903QiJ.A01 = context;
        c53903QiJ.A0A = interfaceC55918RsM;
        c53903QiJ.A0G = qja2;
        c53903QiJ.A04 = c54014Qlp;
        c53903QiJ.A0I = AnonymousClass001.A0w();
        c53903QiJ.A0J = AnonymousClass001.A0t();
        c53903QiJ.A0C = new QPb();
        c53903QiJ.A0K = new AtomicBoolean();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c53903QiJ;
    }

    public static final void A0B(C54044Qmv c54044Qmv, C53692QXa c53692QXa, C53862QhZ c53862QhZ) {
        boolean z = c54044Qmv != null && (AbstractC54082QoB.A0B(c54044Qmv) || c54044Qmv.A0I(PfR.A02));
        c53692QXa.A0U = z;
        if (z) {
            if (c53862QhZ == null) {
                c53862QhZ = new C53862QhZ(2);
            }
            c53692QXa.A0E = c53862QhZ;
        }
    }

    public static final boolean A0C(QZ6 qz6) {
        C24750yX.A0G(qz6, 0);
        if (qz6.A0A != null) {
            return false;
        }
        long j = qz6.A06;
        return j == 0 || j == -1;
    }
}
