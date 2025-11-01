package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bugreporter.imageannotation.BugReportImageAnnotationFragment;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Callable;

/* renamed from: X.Hd7 */
/* loaded from: classes8.dex */
public final class CallableC36777Hd7 implements Callable {

    /* renamed from: $t */
    public final int f2177$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public CallableC36777Hd7(int i, Object obj, Object obj2, Object obj3) {
        this.f2177$t = i;
        this.A00 = obj;
        this.A02 = obj3;
        this.A01 = obj2;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws IOException {
        C1OB c1ob;
        InterfaceC89604Fx interfaceC89604FxACR;
        switch (this.f2177$t) {
            case 0:
                C273418w c273418w = (C273418w) this.A01;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                L9S l9s = (L9S) C273418w.A0D(c273418w);
                File fileA08 = l9s != null ? l9s.A08(C0RG.A00, "bugreporter-doodle-", ".png") : null;
                Uri uriFromFile = fileA08 != null ? Uri.fromFile(fileA08) : null;
                if (uriFromFile == null) {
                    return uriFromFile;
                }
                BugReportImageAnnotationFragment bugReportImageAnnotationFragment = (BugReportImageAnnotationFragment) this.A02;
                C273418w c273418w2 = (C273418w) this.A00;
                C56357S3a c56357S3a = bugReportImageAnnotationFragment.A01;
                if (c56357S3a == null) {
                    return uriFromFile;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(c56357S3a.getWidth(), c56357S3a.getHeight(), Bitmap.Config.ARGB_8888);
                C24750yX.A0C(bitmapCreateBitmap);
                C56357S3a.A01(AbstractC36435HSq.A0S(bitmapCreateBitmap), c56357S3a, C0RG.A01);
                FileOutputStream fileOutputStream = new FileOutputStream(uriFromFile.getPath());
                try {
                    ((InterfaceC44429KwX) C273418w.A0D(c273418w2)).AHG(bitmapCreateBitmap, fileOutputStream);
                    return uriFromFile;
                } finally {
                    fileOutputStream.close();
                }
            case 1:
                c1ob = (C1OB) C1C7.A04((AnonymousClass473) this.A01, 16586);
                interfaceC89604FxACR = ((K8I) this.A02).ACR();
                break;
            case 2:
                c1ob = (C1OB) C1C7.A04((AnonymousClass473) this.A01, 16586);
                interfaceC89604FxACR = ((K8H) this.A02).ACR();
                break;
            case 3:
                C5VS c5vsA00 = C5VS.A00();
                c5vsA00.A08((MediaResource) this.A01);
                ((C40755JRa) this.A02).A01.A0C((FbUserSession) this.A00, c5vsA00);
                return AbstractC93734aB.A0p(c5vsA00);
            case 4:
                return ((AbstractC36549HYc) ((C0M4) this.A02).get()).A00.A02((EffectItem) ((BaseItem) this.A01));
            case 5:
                Bitmap bitmap = (Bitmap) this.A00;
                if (bitmap.isRecycled()) {
                    C2D2.A04((C2D2) this.A01);
                    return null;
                }
                KD9 kd9 = (KD9) this.A02;
                Integer num = KD9.A0c;
                return ((C41747Jms) AbstractC165627oS.A12(kd9.A05, 114885)).A02(bitmap, -16777216, false);
            default:
                C118825ig c118825ig = (C118825ig) this.A00;
                C36611HaM c36611HaM = (C36611HaM) this.A01;
                return AbstractC36610HaL.A00(c118825ig, c36611HaM, c36611HaM.A01, (Map) this.A02);
        }
        return c1ob.A06(C84793wt.A00(((AbstractC91064Mx) interfaceC89604FxACR).A03()));
    }
}
