package p000X;

import android.content.Context;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.messaging.attachments.model.ImageAttachmentDataList;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function0;

/* renamed from: X.HIv */
/* loaded from: classes7.dex */
public final class C36193HIv extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2085$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36193HIv(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        super(0);
        this.f2085$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = obj3;
        this.A03 = obj4;
        this.A04 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f2085$t) {
            case 0:
                C273418w.A0G(((MXA) this.A03).A02);
                break;
            case 1:
                Future future = (Future) this.A02;
                if (!future.isCancelled() && !future.isDone()) {
                    future.cancel(true);
                    C32949Ffp c32949Ffp = (C32949Ffp) this.A03;
                    String str = this.A04;
                    G65 g65 = (G65) this.A01;
                    C31768EsK c31768EsK = (C31768EsK) this.A00;
                    Throwable thA1I = ECF.A1I("MsysMessageSearchDataSource failed with timeout");
                    G8Y g8y = g65.A01;
                    if (g8y == null || !g8y.A00(str)) {
                        c32949Ffp.A0A = true;
                        c32949Ffp.A09 = true;
                        C35326Gq8 c35326Gq8 = c32949Ffp.A04;
                        if (c35326Gq8 != null) {
                            C24750yX.A0G(str, 0);
                            C35326Gq8.A03(c31768EsK, g65, c35326Gq8, str, thA1I);
                            break;
                        }
                    }
                }
                break;
            case 2:
                InterfaceC880948m interfaceC880948m = (InterfaceC880948m) this.A02;
                if (!interfaceC880948m.BVw()) {
                    interfaceC880948m.ADv(null);
                    G5z g5z = (G5z) this.A03;
                    String str2 = this.A04;
                    G5z.A00((C31768EsK) this.A00, (G65) this.A01, g5z, str2, ECF.A1I("MessagingBlendedSearchFetcher failed with timeout"));
                    break;
                }
                break;
            case 3:
                C26181CWp c26181CWp = (C26181CWp) C273418w.A0D(((C179318bq) this.A03).A00);
                C0X0 c0x0 = (C0X0) this.A00;
                ThreadKey threadKey = (ThreadKey) this.A02;
                List list = ((C181488gO) this.A01).A0R;
                C24750yX.A0B(list);
                c26181CWp.A00(new ImageAttachmentDataList(list), c0x0, threadKey, this.A04, AbstractC165597oP.A00(352));
                break;
            case 4:
                C35550GuD c35550GuD = (C35550GuD) this.A03;
                C26181CWp c26181CWp2 = (C26181CWp) C273418w.A0D(c35550GuD.A04);
                C0X0 c0x02 = (C0X0) this.A01;
                ThreadKey threadKey2 = (ThreadKey) this.A02;
                Parcelable parcelable = ((MenuDialogItem) this.A00).A04;
                if (parcelable == null) {
                    throw AnonymousClass001.A0O();
                }
                c26181CWp2.A00(parcelable, c0x02, threadKey2, this.A04, "MESSAGE_ACTION");
                C22470AmA c22470AmA = (C22470AmA) C273418w.A0D(c35550GuD.A05);
                C24750yX.A0G(threadKey2, 0);
                C22470AmA.A00(EnumC26024CNy.MESSAGE_CONTEXT_MENU, EnumC26018CNs.MESSAGE_ACTION, threadKey2, c22470AmA, "click", 0, 0L);
                break;
            case 5:
                C272118f.A01(114768);
                throw AnonymousClass001.A0R("richVideoPlayerEventBus");
            case 6:
                C273418w.A0G(((C33999Fzf) this.A03).A00);
                Context context = (Context) this.A00;
                C186298pl c186298pl = (C186298pl) this.A02;
                String str3 = this.A04;
                C0X0 c0x03 = (C0X0) this.A01;
                C24750yX.A0G(context, 0);
                C18Q.A0W(c186298pl, str3, c0x03);
                Object obj = c186298pl.A01;
                if (obj != null) {
                    N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.bloks.mwb.scams.marketplace.ixt.interstitial");
                    n3iA0D.A02("other_user_id", String.valueOf(c186298pl.A00));
                    n3iA0D.A02("thread_id", String.valueOf(obj));
                    n3iA0D.A02("intervention_scenario", str3);
                    AbstractC76803hP.A06().A0A(context, c0x03, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA0D.A00(), 75, 75);
                    break;
                }
                break;
            default:
                return AbstractC41147Jcw.A00((Context) this.A01, (FragmentActivity) this.A00, (InterfaceC44492KxZ) this.A03, (KL1) this.A02, this.A04);
        }
        return C0Es.A00;
    }
}
