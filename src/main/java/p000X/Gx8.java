package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.OpenMessageServerFetchStart;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class Gx8 implements MailboxCallback {

    /* renamed from: $t */
    public final int f1969$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    @NeverInline
    public Gx8(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.f1969$t = i;
        this.A03 = obj2;
        this.A00 = obj;
        this.A02 = obj4;
        this.A01 = obj3;
        this.A04 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        HNG hng;
        ImmutableList immutableListM410of;
        switch (this.f1969$t) {
            case 0:
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n != null) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    int iA04 = C18N.A04(ecsA0n);
                    for (int i = 0; i < iA04; i++) {
                        String strA0q = AbstractC22357AkI.A0q(ecsA0n, i);
                        if (strA0q != null) {
                            Boolean bool = Boolean.FALSE;
                            String strA16 = AbstractC93734aB.A16(ecsA0n, i, 0);
                            C2N6.A07(strA16, "messageId");
                            C41331rM c41331rM = (C41331rM) this.A03;
                            ImmutableList immutableListA03 = C41331rM.A03(AbstractC22357AkI.A0r(ecsA0n, i));
                            C51b c51b = C41331rM.A01(c41331rM).A0F((FbUserSession) this.A01) ? C51b.A0K : ((ThreadSummary) this.A02).A0i.A11() ? C51b.A0F : C51b.A07;
                            String strA0s = AbstractC22356AkH.A0s(ecsA0n.mResultSet, i, 6);
                            String str = this.A04;
                            C2N6.A07(str, "threadKey");
                            builder.add((Object) new MessageSearchMessageModel((ThreadSummary) this.A02, c51b, immutableListA03, bool, ECG.A0o(ecsA0n.mResultSet, i, 3), ECG.A0o(ecsA0n.mResultSet, i, 2), null, strA0q, strA16, null, null, strA0s, ecsA0n.mResultSet.getString(i, 7), AbstractC93734aB.A16(ecsA0n, i, 7), str, AbstractC93734aB.A07(ecsA0n.mResultSet.getLong(i, 2)), false));
                        }
                    }
                    hng = (HNG) this.A00;
                    immutableListM410of = builder.build();
                } else {
                    hng = (HNG) this.A00;
                    immutableListM410of = ImmutableList.m410of();
                }
                C24750yX.A0C(immutableListM410of);
                hng.Bwj(immutableListM410of);
                break;
            case 1:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e == null || C18N.A04(ecsA0e) <= 0 || !ecsA0e.mResultSet.getBoolean(0, 0)) {
                    Object obj2 = this.A03;
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                    String str2 = this.A04;
                    ThreadKey threadKey = (ThreadKey) this.A02;
                    Object obj3 = this.A00;
                    Object objA01 = C272118f.A01(67808);
                    C273418w c273418wA02 = AbstractC29061Hl.A02(anonymousClass473, 16585);
                    C2S9 c2s9 = (C2S9) AbstractC29061Hl.A06(anonymousClass473, 65705);
                    C144996pk.A00(new OpenMessageServerFetchStart(str2.hashCode()));
                    c2s9.A02(new DTJ(objA01, obj2, obj3, c273418wA02, anonymousClass473, str2, 2), Integer.valueOf(ThreadKey.A00(threadKey.A06)), str2, threadKey.A0x());
                    break;
                } else {
                    ((C70063Ja) this.A00).A00(true);
                    break;
                }
                break;
            case 2:
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 != null && C18N.A04(ecsA0e2) > 0) {
                    int integer = ecsA0e2.mResultSet.getInteger(0, 1);
                    int iA01 = AbstractC22357AkI.A01(ecsA0e2, 0);
                    long j = ecsA0e2.mResultSet.getLong(0, 0);
                    String string = ecsA0e2.mResultSet.getString(0, 44);
                    String string2 = ecsA0e2.mResultSet.getString(0, 23);
                    String string3 = ecsA0e2.mResultSet.getString(0, 41);
                    if (string3 == null) {
                        string3 = null;
                    }
                    String strA00 = AbstractC157667aQ.A00(AbstractC140736iB.A00, string3);
                    boolean z = ecsA0e2.mResultSet.getBoolean(0, 42);
                    C32940FfY c32940FfY = (C32940FfY) AbstractC165627oS.A12((Context) this.A00, 101177);
                    C23Q c23q = (C23Q) this.A03;
                    C48262MyE c48262MyE = (C48262MyE) C273418w.A0D(c23q.A01);
                    FbUserSession fbUserSession = c23q.A00;
                    C24750yX.A0F(string);
                    c48262MyE.A00(fbUserSession, string, string2, this.A04, (Map) this.A01, integer, iA01, j, z);
                    if (strA00 != null) {
                        List list = (List) this.A02;
                        try {
                            Uri uriA04 = C0C4.A04(strA00);
                            if (uriA04 != null) {
                                if (list != null) {
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        if (((HNR) it.next()).BR7(uriA04)) {
                                        }
                                    }
                                    c32940FfY.A00(uriA04, fbUserSession);
                                } else {
                                    c32940FfY.A00(uriA04, fbUserSession);
                                }
                            }
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    }
                    if (z) {
                        C23Q.A00(c23q).A01(null, integer, iA01);
                        break;
                    }
                }
                break;
            default:
                ECS ecsA0e3 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e3 != null && C18N.A04(ecsA0e3) > 0) {
                    int integer2 = ecsA0e3.mResultSet.getInteger(0, 1);
                    int iA012 = AbstractC22357AkI.A01(ecsA0e3, 0);
                    long j2 = ecsA0e3.mResultSet.getLong(0, 0);
                    String string4 = ecsA0e3.mResultSet.getString(0, 44);
                    String string5 = ecsA0e3.mResultSet.getString(0, 23);
                    String strA002 = AbstractC157667aQ.A00((InterstitialTriggerContext) this.A03, ecsA0e3.mResultSet.getString(0, 41));
                    boolean z2 = ecsA0e3.mResultSet.getBoolean(0, 42);
                    C32940FfY c32940FfY2 = (C32940FfY) AbstractC165627oS.A12((Context) this.A00, 101177);
                    ECG.A1S((AbstractC62992t9) this.A02, z2);
                    C23Q c23q2 = (C23Q) this.A01;
                    C48262MyE c48262MyE2 = (C48262MyE) C273418w.A0D(c23q2.A01);
                    FbUserSession fbUserSession2 = c23q2.A00;
                    C24750yX.A0F(string4);
                    c48262MyE2.A00(fbUserSession2, string4, string5, this.A04, null, integer2, iA012, j2, z2);
                    if (strA002 != null) {
                        try {
                            Uri uriA042 = C0C4.A04(strA002);
                            if (uriA042 != null) {
                                c32940FfY2.A00(uriA042, fbUserSession2);
                                break;
                            }
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                            return;
                        }
                    }
                }
                break;
        }
    }
}
