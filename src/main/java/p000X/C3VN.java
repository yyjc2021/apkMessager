package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.omnistore.OmnistoreMqtt;
import com.facebook.omnistore.mqtt.FacebookOmnistoreMqtt;
import com.google.common.collect.ImmutableList;
import java.lang.ref.Reference;
import java.util.concurrent.TimeUnit;

/* renamed from: X.3VN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3VN implements C4LW {

    /* renamed from: $t */
    public final int f329$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C3VN(Object obj, Object obj2, String str, int i) {
        this.f329$t = i;
        this.A00 = obj2;
        this.A02 = str;
        this.A01 = obj;
    }

    public static C48c A00(C2SN c2sn) {
        return C2SN.A00(c2sn).edit();
    }

    public static void A01(C48c c48c, C28061Ce c28061Ce, String str, double d) {
        c48c.Ck3(c28061Ce.A06(str), d);
        c48c.commit();
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f329$t) {
            case 0:
                C18960nH.A0E("MessengerInboxTrayValueModelWeightsFetcher", "Failed to fetch value model weights");
                break;
            case 1:
                C18960nH.A0Q(AbstractC93724aA.A00(852), th, ECE.A00(396));
                break;
            case 2:
                C24750yX.A0G(th, 0);
                boolean z = th instanceof C198659a0;
                String strA00 = AbstractC93724aA.A00(817);
                if (z || (th instanceof RemoteException)) {
                    C18960nH.A0L(strA00, "Publish on topic %s failed", th, this.A02);
                } else {
                    C273418w.A06(((FacebookOmnistoreMqtt) this.A01).fbErrorReporter$delegate).softReport(strA00, "Unexpected publish failure", th);
                }
                ((OmnistoreMqtt.PublishCallback) this.A00).onFailure();
                break;
            default:
                C24750yX.A0G(th, 0);
                Integer num = (Integer) this.A01;
                C18960nH.A0L("StickerFetchProviderImpl", "Fetching %s failed", th, C7VR.A00(num));
                C137236bs c137236bs = (C137236bs) ((Reference) this.A00).get();
                if (c137236bs != null) {
                    AbstractC167517se.A02(c137236bs, C7VQ.A00(num, ImmutableList.m410of(), this.A02));
                    break;
                }
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Object obj2;
        switch (this.f329$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null) {
                    C32G c32g = (C32G) obj2;
                    if (c32g.A0w() != null && c32g.A0w().A0L(1230441723, C668931f.class, 1852160846) != null && c32g.A0w().hasFieldValue(-1173501914)) {
                        TreeJNI treeJNIA0L = c32g.A0w().A0L(1230441723, C668931f.class, 1852160846);
                        C2SN c2sn = (C2SN) this.A01;
                        String str = this.A02;
                        long millis = TimeUnit.SECONDS.toMillis(c32g.A0w().getTimeValue(-1173501914));
                        C48c c48cA00 = A00(c2sn);
                        c48cA00.CkB(C2SN.A0A.A06(str), millis);
                        c48cA00.commit();
                        A01(A00(c2sn), C2SN.A09, str, treeJNIA0L.getDoubleValue(-308731332));
                        A01(A00(c2sn), C2SN.A05, str, treeJNIA0L.getDoubleValue(-1098879691));
                        A01(A00(c2sn), C2SN.A02, str, treeJNIA0L.getDoubleValue(-34839492));
                        A01(A00(c2sn), C2SN.A06, str, treeJNIA0L.getDoubleValue(-238115686));
                        A01(A00(c2sn), C2SN.A04, str, treeJNIA0L.getDoubleValue(1460421217));
                        A01(A00(c2sn), C2SN.A03, str, treeJNIA0L.getDoubleValue(-1566679829));
                        A01(A00(c2sn), C2SN.A01, str, treeJNIA0L.getDoubleValue(1588276954));
                        A01(A00(c2sn), C2SN.A0E, str, treeJNIA0L.getDoubleValue(1785673986));
                        A01(A00(c2sn), C2SN.A0D, str, treeJNIA0L.getDoubleValue(-2007839052));
                        A01(A00(c2sn), C2SN.A08, str, treeJNIA0L.getDoubleValue(1705325163));
                        A01(A00(c2sn), C2SN.A0C, str, treeJNIA0L.getDoubleValue(-1545061888));
                        A01(A00(c2sn), C2SN.A07, str, treeJNIA0L.getDoubleValue(-1834745148));
                        if (c32g.A0w().A0t(37109963) != null) {
                            String strA0t = c32g.A0w().A0t(37109963);
                            C24750yX.A0G(strA0t, 1);
                            C48c c48cA002 = A00(c2sn);
                            c48cA002.CkF(C2SN.A0B.A06(str), strA0t);
                            c48cA002.commit();
                            break;
                        }
                    }
                }
                break;
            case 1:
                String str2 = (String) obj;
                String strA00 = AbstractC93724aA.A00(894);
                String str3 = this.A02;
                if (strA00.equals(str3)) {
                    C1073952q.A05((FbUserSession) this.A01, (C1073952q) this.A00, str2, null);
                }
                if ("ReadLocally".equals(str3)) {
                    C1073952q c1073952q = (C1073952q) this.A00;
                    ImmutableList immutableList = C1073952q.A0E;
                    boolean zA1X = C18N.A1X(C18N.A0N(c1073952q.A05), 36312857567303644L);
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    if (!zA1X) {
                        C1073952q.A05(fbUserSession, c1073952q, str2, null);
                        break;
                    } else {
                        Intent intentA08 = AnonymousClass001.A08("com.facebook.stella.ipc.messenger.ACTION_MARK_THREAD_NOTIFICATION_READ");
                        intentA08.putExtra(ECE.A00(73), str2);
                        intentA08.putExtra(AbstractC93724aA.A00(451), SystemClock.elapsedRealtime());
                        ((C30383EKq) c1073952q.A08.get()).A01((Context) c1073952q.A03.get(), intentA08, fbUserSession, AbstractC93724aA.A00(763));
                        break;
                    }
                }
                break;
            case 2:
                ((OmnistoreMqtt.PublishCallback) this.A00).onSuccess();
                break;
            default:
                C137236bs c137236bs = (C137236bs) ((Reference) this.A00).get();
                if (c137236bs != null) {
                    AbstractC167517se.A02(c137236bs, C7VQ.A00((Integer) this.A01, obj, this.A02));
                    break;
                }
                break;
        }
    }
}
