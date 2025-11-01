package p000X;

import android.os.Handler;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public final class HDU implements Runnable {
    public static final String __redex_internal_original_name = "BloksNavigationEventDispatcher$1";
    public final /* synthetic */ N21 A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ InterfaceC44079Kqk[] A02;

    public HDU(N21 n21, String str, InterfaceC44079Kqk[] interfaceC44079KqkArr) {
        this.A00 = n21;
        this.A02 = interfaceC44079KqkArr;
        this.A01 = str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0018 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0018 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        String str;
        EnumC30323EIe enumC30323EIe;
        Runnable hca;
        EnumC30323EIe enumC30323EIe2;
        String str2;
        for (InterfaceC44079Kqk interfaceC44079Kqk : this.A02) {
            String str3 = this.A01;
            C34594Gc5 c34594Gc5 = (C34594Gc5) interfaceC44079Kqk;
            switch (c34594Gc5.f1821$t) {
                case 0:
                    int iHashCode = str3.hashCode();
                    if (iHashCode != -397236045) {
                        if (iHashCode != 361006941) {
                            if (iHashCode != 1246727742) {
                                break;
                            }
                            str2 = "bk.action.bloks.DismissBottomSheet";
                            if (str3.equals(str2)) {
                                ((FbFragmentActivity) c34594Gc5.A00).finish();
                                break;
                            } else {
                                break;
                            }
                        } else if (!str3.equals("bk.action.navigation.CloseScreen")) {
                            break;
                        }
                    }
                    str2 = "OnDismissDialog";
                    if (str3.equals(str2)) {
                    }
                case 1:
                    C30377EKj c30377EKj = (C30377EKj) c34594Gc5.A00;
                    C30317EHx c30317EHx = c30377EKj.A00;
                    C27501CwE c27501CwE = c30377EKj.A01;
                    Handler handler = (Handler) AbstractC272018e.A05(16396);
                    switch (str3.hashCode()) {
                        case -971191021:
                            if (str3.equals("bk.action.navigation.ResumeStoryViewer")) {
                                enumC30323EIe = EnumC30323EIe.A05;
                                hca = new HCA(enumC30323EIe, c30317EHx);
                                handler.post(hca);
                                break;
                            } else {
                                break;
                            }
                        case 361006941:
                            if (str3.equals("bk.action.navigation.CloseScreen")) {
                                MontageViewerFragment montageViewerFragment = c27501CwE.A01;
                                AbstractC30342EIz abstractC30342EIz = montageViewerFragment.A0L;
                                if (abstractC30342EIz != null) {
                                    abstractC30342EIz.A02();
                                }
                                MontageViewerFragment.A0g(montageViewerFragment, true);
                                break;
                            } else {
                                break;
                            }
                        case 1246727742:
                            if (str3.equals("bk.action.bloks.DismissBottomSheet")) {
                                enumC30323EIe = EnumC30323EIe.A04;
                                hca = new HCA(enumC30323EIe, c30317EHx);
                                handler.post(hca);
                                break;
                            } else {
                                break;
                            }
                        case 1457845398:
                            if (str3.equals(AbstractC56223RyW.A00(31))) {
                                enumC30323EIe2 = EnumC30323EIe.A04;
                                hca = new HC9(enumC30323EIe2, c30317EHx);
                                handler.post(hca);
                                break;
                            } else {
                                break;
                            }
                        case 1587159128:
                            if (str3.equals("bk.action.navigation.PauseStoryViewer")) {
                                enumC30323EIe2 = EnumC30323EIe.A05;
                                hca = new HC9(enumC30323EIe2, c30317EHx);
                                handler.post(hca);
                                break;
                            } else {
                                break;
                            }
                    }
                case 2:
                    switch (str3.hashCode()) {
                        case -816500474:
                            str = "msg.action.mds.toast.Dismiss";
                            if (str3.equals(str)) {
                                AnonymousClass001.A09().post(new RunnableC35985HAf((Function0) c34594Gc5.A00));
                                break;
                            } else {
                                break;
                            }
                        case -397236045:
                            str = "OnDismissDialog";
                            if (str3.equals(str)) {
                            }
                            break;
                        case 361006941:
                            if (!str3.equals("bk.action.navigation.CloseScreen")) {
                                break;
                            }
                            break;
                        case 1246727742:
                            str = "bk.action.bloks.DismissBottomSheet";
                            if (str3.equals(str)) {
                            }
                            break;
                    }
                default:
                    switch (str3.hashCode()) {
                        case -816500474:
                            str2 = "msg.action.mds.toast.Dismiss";
                            if (str3.equals(str2)) {
                            }
                            break;
                        case -397236045:
                            str2 = "OnDismissDialog";
                            if (str3.equals(str2)) {
                            }
                            break;
                        case 361006941:
                            break;
                        case 1246727742:
                            str2 = "bk.action.bloks.DismissBottomSheet";
                            if (str3.equals(str2)) {
                            }
                            break;
                    }
            }
        }
    }
}
