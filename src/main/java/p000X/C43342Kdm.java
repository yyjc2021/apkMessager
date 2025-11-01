package p000X;

import android.os.Bundle;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Kdm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43342Kdm extends AnonymousClass110 implements Function1 {

    /* renamed from: $t */
    public final int f2532$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C43342Kdm(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f2532$t = i;
        switch (i) {
            case 0:
                cls = C59779TxW.class;
                str = "add(Ljava/lang/Object;)Z";
                i2 = 8;
                i3 = 1;
                str2 = "add";
                break;
            case 1:
                cls = C89744Gn.class;
                str = "dispatchEvent(Ljava/lang/Object;)Ljava/lang/Object;";
                i2 = 8;
                i3 = 1;
                str2 = "dispatchEvent";
                break;
            case 2:
            case 4:
            case 5:
                cls = C39644IsY.class;
                str = "navToMEmuOnboarding$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Lcom/meta/metaai/imagine/creation/impl/viewmodel/MEmuOnboardingInputData;ZZ)V";
                i2 = 0;
                i3 = 1;
                str2 = "navToMEmuOnboarding";
                break;
            case 3:
            case 6:
                cls = C39644IsY.class;
                str = "navToResults$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Ljava/lang/String;Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str2 = "navToResults";
                break;
            case 7:
            case 8:
                cls = C37455Hqz.class;
                str = "handleImagineEvent(Lcom/meta/metaai/imagine/creation/impl/viewmodel/ImagineEvent;Z)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleImagineEvent";
                break;
            default:
                cls = ImagineVideoViewModel.class;
                str = "onPromptPieceSelected(Lcom/meta/metaai/imagine/video/model/ImagineVideoPromptPiece;Z)V";
                i2 = 0;
                i3 = 1;
                str2 = "onPromptPieceSelected";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f2532$t) {
            case 0:
                ((C59779TxW) this.receiver).A0E(obj);
                break;
            case 1:
                ((C89744Gn) this.receiver).A00(obj);
                break;
            case 3:
            case 6:
                String strA0v = AbstractC22356AkH.A0v(obj);
                C39644IsY c39644IsY = (C39644IsY) this.receiver;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("prompt", strA0v);
                bundleA0G.putParcelable("passthrough_image", AbstractC08260Ek.A00(null));
                AbstractC36439HSu.A16(bundleA0G, AbstractC22360AkL.A0H(c39644IsY), C39622IsC.class);
                break;
            case 7:
            case 8:
                InterfaceC44170KsE interfaceC44170KsE = (InterfaceC44170KsE) obj;
                C24750yX.A0G(interfaceC44170KsE, 0);
                ((C37455Hqz) this.receiver).A0E(interfaceC44170KsE, false);
                break;
            case 9:
                C40343JAm c40343JAm = (C40343JAm) obj;
                C24750yX.A0G(c40343JAm, 0);
                ((ImagineVideoViewModel) this.receiver).A0L(c40343JAm, false);
                break;
        }
        return C0Es.A00;
    }
}
