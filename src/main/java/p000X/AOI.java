package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.media.download.params.response.DownloadedMedia;
import com.facebook.rtcactivity.RtcActivity;
import com.facebook.rtcactivity.RtcActivityCoordinatorImpl;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AOI implements C4LW {

    /* renamed from: $t */
    public final int f828$t;
    public final Object A00;
    public final String A01;

    public AOI(String str, Object obj, int i) {
        this.f828$t = i;
        this.A01 = str;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f828$t) {
            case 0:
                C97Q.A00(EnumC182828j0.NONE, (C97Q) this.A00, this.A01);
                break;
            case 1:
                C209049we c209049we = (C209049we) this.A00;
                String str = this.A01;
                Boolean boolA0g = C18N.A0g();
                Iterator it = c209049we.A01.iterator();
                while (it.hasNext()) {
                    ((InterfaceC21948Ad7) it.next()).CWT(str, boolA0g);
                }
                break;
            case 2:
                AbstractC165607oQ.A1D((Context) this.A00, 2132026170, 0);
                break;
            case 3:
                C24750yX.A0G(th, 0);
                String strValueOf = String.valueOf(th.getMessage());
                C78343kV.A03.A02("WebrtcActivityCoordinator", "Failed to start RtcActivity: %s", th, strValueOf);
                RtcActivityCoordinatorImpl rtcActivityCoordinatorImpl = ((AGZ) this.A00).A05;
                String str2 = this.A01;
                if (rtcActivityCoordinatorImpl.mPendingRemoteActivityIds.contains(str2)) {
                    rtcActivityCoordinatorImpl.mPendingRemoteActivityIds.remove(str2);
                    rtcActivityCoordinatorImpl.declineStartRequestNative(str2, strValueOf);
                    break;
                }
                break;
            case 4:
                C24750yX.A0G(th, 0);
                ((C4LW) this.A00).onFailure(th);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0081  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws Resources.NotFoundException {
        HT4 ht4;
        HT4 ht4A0J;
        Resources resources;
        int i;
        HT4 ht42;
        boolean z;
        HT4 ht43;
        TreeJNI treeJNIA0L;
        switch (this.f828$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                C97Q.A00((abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C194109Ec.class, 1811691358, -252420316)) == null) ? null : (EnumC182828j0) ht4A0J.A0h(EnumC182828j0.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 394617350), (C97Q) this.A00, this.A01);
                break;
            case 1:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                Boolean boolValueOf = (abstractC1519679d2 == null || (ht43 = (HT4) abstractC1519679d2.A03) == null || (treeJNIA0L = ht43.A0L(-514276788, C194129Ee.class, 1991110329)) == null) ? null : Boolean.valueOf(treeJNIA0L.getBooleanValue(-892481550));
                C209049we c209049we = (C209049we) this.A00;
                String str = this.A01;
                Iterator it = c209049we.A01.iterator();
                while (it.hasNext()) {
                    ((InterfaceC21948Ad7) it.next()).CWT(str, boolValueOf);
                }
                break;
            case 2:
                DownloadedMedia downloadedMedia = (DownloadedMedia) obj;
                String string = this.A01;
                if (string == null) {
                    if (downloadedMedia == null) {
                        string = "";
                    } else {
                        int iIntValue = downloadedMedia.A01.intValue();
                        if (iIntValue == 0) {
                            resources = ((Context) this.A00).getResources();
                            i = 2132026171;
                        } else if (iIntValue != 1) {
                            if (iIntValue == 2) {
                                resources = ((Context) this.A00).getResources();
                                i = 2132026170;
                            }
                            string = "";
                        } else {
                            resources = ((Context) this.A00).getResources();
                            i = 2132026169;
                        }
                        string = resources.getString(i);
                    }
                }
                AbstractC165607oQ.A1G((Context) this.A00, string, 0);
                break;
            case 3:
                RtcActivity rtcActivity = (RtcActivity) obj;
                if (rtcActivity != null) {
                    ((AGZ) this.A00).A05.acceptStartRequest(rtcActivity, AnonymousClass001.A0w());
                    break;
                } else {
                    C78343kV.A03.A06("WebrtcActivityCoordinator", "onReceivedRequestStartActivity returned null activity", C18N.A1Z());
                    break;
                }
            case 4:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 != null && (ht42 = (HT4) abstractC1519679d3.A03) != null) {
                    String strA0t = ht42.A0t(752641086);
                    String strA0t2 = ht42.A0t(1879474642);
                    boolean booleanValue = ht42.getBooleanValue(-1099189116);
                    boolean booleanValue2 = ht42.getBooleanValue(-1433294616);
                    C6J2 c6j2 = (C6J2) ht42.A0h(C6J2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -351684304);
                    if (booleanValue || !booleanValue2) {
                        z = false;
                    } else {
                        z = true;
                        if (c6j2 != C6J2.VOD_READY) {
                        }
                    }
                    if (strA0t == null) {
                        Locale locale = Locale.ROOT;
                        Boolean boolValueOf2 = Boolean.valueOf(booleanValue);
                        Boolean boolValueOf3 = Boolean.valueOf(z);
                        if (strA0t2 == null) {
                            strA0t2 = StrictModeDI.empty;
                        }
                        ((C4LW) this.A00).onFailure(new Throwable(C18N.A0x(locale, "VideoDetailFragment does not have valid url or manifest: isLiveStreaming=%b, wasLiveVodReady=%b, url=%s, manifest=%s", Arrays.copyOf(new Object[]{boolValueOf2, boolValueOf3, StrictModeDI.empty, strA0t2}, 4))));
                        break;
                    } else {
                        C4LW c4lw = (C4LW) this.A00;
                        String str2 = this.A01;
                        Uri uriA0F = AbstractC93734aB.A0F(strA0t);
                        C200639fN c200639fN = new C200639fN();
                        c200639fN.A03 = str2;
                        c200639fN.A00 = uriA0F;
                        c200639fN.A02 = strA0t2;
                        c200639fN.A05 = booleanValue;
                        c200639fN.A04 = booleanValue2;
                        c200639fN.A01 = c6j2;
                        c200639fN.A06 = z;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c4lw.onSuccess(c200639fN);
                        break;
                    }
                } else {
                    ((C4LW) this.A00).onFailure(new Throwable("Video is not available"));
                    break;
                }
        }
    }
}
