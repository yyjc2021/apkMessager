package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.events.plugins.p048qp.publicchats.EventBanner;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nct */
/* loaded from: classes9.dex */
public final class C48897Nct implements Observer {

    /* renamed from: $t */
    public final int f2865$t;
    public final Object A00;
    public final Object A01;

    public C48897Nct(LiveData liveData, Observer observer, int i) {
        this.f2865$t = i;
        switch (i) {
            case 4:
                this.A01 = observer;
                this.A00 = liveData;
                break;
            case 15:
            case 16:
            case 17:
            case 18:
                this.A00 = liveData;
                this.A01 = observer;
                break;
            default:
                this.A01 = liveData;
                this.A00 = observer;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:306:0x003e, code lost:
    
        if (r0 != false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x0095, code lost:
    
        if (p000X.NPO.A07(r12) == false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0195, code lost:
    
        if (p000X.C273418w.A0B(r2.A06).Atr(p000X.C18O.A0K(p000X.C1DM.A1K, java.lang.String.valueOf(r1.A00)), -1) < r6) goto L355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x019c, code lost:
    
        if (p000X.AbstractC27860DAt.A06(r12) != false) goto L355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x019e, code lost:
    
        r5 = r2.A00;
        r9 = (p000X.LC1) r13.A00;
        r4 = r12.size();
        r1 = r2.A00;
        r0 = 2132032742;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x01ae, code lost:
    
        if (r4 != 1) goto L358;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x01b0, code lost:
    
        r0 = 2132035268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x01b3, code lost:
    
        p000X.AbstractC27860DAt.A01(r5, new p000X.ViewOnClickListenerC48816NbT(r12, r2, 22), null, new p000X.NrZ(r2, r12, 1), r9, p000X.C18N.A0t(r1, r0), null, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x01ce, code lost:
    
        if (com.facebook.messaging.model.threadkey.ThreadKey.A0a(r2.A07) == false) goto L361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x01d0, code lost:
    
        p000X.AbstractC27860DAt.A03(r5, r2.A03, r2.A08, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x01dd, code lost:
    
        if (p000X.C2TH.A08(r2.A08) != false) goto L440;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x01df, code lost:
    
        p000X.AbstractC27860DAt.A05(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x01e2, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:435:? A[RETURN, SYNTHETIC] */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        Long l;
        Capabilities capabilities;
        MediatorLiveData mediatorLiveData;
        Object nd8;
        LiveData liveData;
        boolean zA06;
        NPO npo;
        boolean zA05;
        View view;
        TextView textView;
        switch (this.f2865$t) {
            case 0:
                C46812MRc c46812MRc = (C46812MRc) obj;
                C24750yX.A0G(c46812MRc, 0);
                ((Function1) this.A01).invoke(AnonymousClass001.A1T(c46812MRc.A01) ? c46812MRc.A00 : null);
                ((LiveData) this.A00).removeObservers(ProcessLifecycleOwner.newInstance);
                return;
            case 1:
                List list = (List) obj;
                C24750yX.A0G(list, 0);
                EventBanner eventBanner = (EventBanner) this.A01;
                if (!C2TH.A08(eventBanner.A08)) {
                    break;
                } else {
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        if (it.hasNext() && (r6 = EventBanner.A00((r1 = (BQZ) it.next()), eventBanner)) != 0) {
                            break;
                        }
                    }
                    ((LC1) this.A00).A00();
                    return;
                }
            case 2:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                Capabilities capabilities2 = threadSummary != null ? threadSummary.A13 : null;
                LTT ltt = (LTT) this.A01;
                boolean z = false;
                if (capabilities2 != null && (capabilities = threadSummary.A13) != null) {
                    if (ltt.A01 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    if (C18N.A1X(C1CO.A08(), 36323766786609805L) && C5TP.A01(capabilities)) {
                        z = true;
                    }
                }
                ltt.A06 = z;
                ltt.A00 = (threadSummary == null || (l = threadSummary.A1Y) == null) ? ((ThreadKey) this.A00).A0w() : l.longValue();
                ltt.A1X(ltt.A06);
                return;
            case 3:
                ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel, 0);
                ThreadSummary threadSummary2 = threadSummaryDataModel.A00;
                if (threadSummary2 != null) {
                    LiveData liveData2 = (LiveData) this.A00;
                    C171167ys c171167ys = (C171167ys) this.A01;
                    liveData2.removeObserver(this);
                    if (C171167ys.A01(threadSummary2)) {
                        UserKey userKeyA0P = AbstractC93744aC.A0P(c171167ys.A0B.A02);
                        C2BR c2br = (C2BR) C273418w.A0D(c171167ys.A07);
                        FbUserSession fbUserSession = c171167ys.A01;
                        Context context = c171167ys.A00;
                        C24750yX.A0F(userKeyA0P);
                        C2BT c2btA00 = c2br.A00(context, fbUserSession, userKeyA0P);
                        C2BK c2bk = (C2BK) AbstractC29061Hl.A06(fbUserSession, 66825);
                        C2BW c2bw = (C2BW) AbstractC29061Hl.A04(context, fbUserSession, 69180);
                        c2btA00.A01 = new C187188rL(new C187188rL(c2bw.A00(c2bw.A01(C2BX.A00)), c2bk, 1), c2bk, 0);
                        c2btA00.A01(new C21188ABs(c171167ys, 4));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ((Observer) this.A01).onChanged(obj);
                AbstractC44810L6p.A19(this, this.A00);
                return;
            case 5:
                NPO npo2 = (NPO) obj;
                if (NPO.A05(npo2) || NPO.A07(npo2)) {
                    ((LLs) ((O1Z) this.A00).A00).A02.removeSource((LiveData) this.A01);
                }
                ((LLs) ((O1Z) this.A00).A00).A02.postValue(npo2);
                return;
            case 6:
                C46883MUi c46883MUi = (C46883MUi) obj;
                AbstractC44810L6p.A19(this, this.A01);
                RunnableC50180OFo runnableC50180OFo = (RunnableC50180OFo) this.A00;
                LLs lLs = runnableC50180OFo.A02;
                OXA oxa = runnableC50180OFo.A03;
                C58563TSr c58563TSr = runnableC50180OFo.A00;
                C48643NDz c48643NDz = runnableC50180OFo.A05;
                MPX mpx = runnableC50180OFo.A04;
                LK6 lk6 = new LK6(lLs, oxa, mpx, c48643NDz);
                MutableLiveData mutableLiveData = lLs.A04;
                Executor executor = lLs.A08.A00.A03;
                C06D.A02(c46883MUi);
                C06D.A02(mpx);
                C48371N0o c48371N0o = new C48371N0o();
                c48371N0o.A06 = executor;
                c48371N0o.A02 = c46883MUi;
                c48371N0o.A00 = lk6;
                c48371N0o.A01 = c58563TSr;
                c48371N0o.A04 = null;
                c48371N0o.A05 = mpx;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ND8.A00(mutableLiveData, c48371N0o);
                return;
            case 7:
                C45044LLm c45044LLm = ((O1V) this.A00).A02;
                C48643NDz c48643NDz2 = (C48643NDz) this.A01;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putBoolean("AUTH_FLOW_UTIL_HAVE_ASKED_FOR_BIO_SETUP", true);
                ND8.A00(c45044LLm.A02, new C82663sU(c48643NDz2, bundleA0G));
                return;
            case 8:
                LiveData liveData3 = (LiveData) this.A01;
                LLM llm = (LLM) this.A00;
                liveData3.postValue(new C82663sU(obj, llm.A01.A04.getValue()));
                if (AnonymousClass001.A0K().equals(llm.A01.A02.getValue())) {
                    return;
                }
                view = llm.A00.A01;
                view.setVisibility(8);
                return;
            case 9:
                NPO npo3 = (NPO) obj;
                if (!NPO.A07(npo3)) {
                    if (NPO.A05(npo3)) {
                        LLt lLt = (LLt) this.A00;
                        lLt.A03.removeSource((LiveData) this.A01);
                        mediatorLiveData = lLt.A04;
                        nd8 = npo3.A02;
                    }
                    liveData = ((LLt) this.A00).A02;
                    zA06 = NPO.A06(npo3);
                    liveData.postValue(Boolean.valueOf(zA06));
                    return;
                }
                LLt lLt2 = (LLt) this.A00;
                Object obj2 = npo3.A01;
                C06D.A02(obj2);
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putString("AUTH_FLOW_UTIL_PASSWORD_ENTERED", (String) obj2);
                mediatorLiveData = lLt2.A03;
                nd8 = new ND8(NPO.A02(new C82663sU(null, bundleA0G2)));
                mediatorLiveData.postValue(nd8);
                liveData = ((LLt) this.A00).A02;
                zA06 = NPO.A06(npo3);
                liveData.postValue(Boolean.valueOf(zA06));
                return;
            case 10:
                ((View) this.A01).setVisibility(AbstractC165627oS.A01(((Boolean) obj).booleanValue() ? 1 : 0));
                return;
            case 11:
                boolean zEqualsIgnoreCase = "LOCKED".equalsIgnoreCase(((MPZ) obj).A00);
                TextView textView2 = (TextView) this.A01;
                Preconditions.checkNotNull(textView2);
                textView = textView2;
                if (!zEqualsIgnoreCase) {
                    textView2.setVisibility(8);
                    return;
                }
                textView.setVisibility(0);
                textView.setText(2132022637);
                return;
            case 12:
                NPO npo4 = (NPO) obj;
                if (NPO.A07(npo4)) {
                    Object obj3 = npo4.A01;
                    C06D.A02(obj3);
                    boolean zEqualsIgnoreCase2 = "LOCKED".equalsIgnoreCase(((MPZ) obj3).A00);
                    TextView textView3 = (TextView) this.A01;
                    Preconditions.checkNotNull(textView3);
                    textView = textView3;
                    view = textView3;
                    break;
                } else {
                    return;
                }
            case 13:
                LiveData[] liveDataArr = (LiveData[]) this.A00;
                int i = 0;
                zA06 = false;
                do {
                    zA06 |= NPO.A06((NPO) liveDataArr[i].getValue());
                    i++;
                } while (i < 4);
                liveData = (LiveData) this.A01;
                liveData.postValue(Boolean.valueOf(zA06));
                return;
            case 14:
                NKp nKp = ((C45036LLe) this.A00).A02;
                NPO npoA00 = NPO.A00((NPO) this.A01, obj);
                C45036LLe c45036LLe = nKp.A03;
                if (c45036LLe.getValue() != npoA00) {
                    c45036LLe.setValue(npoA00);
                    return;
                }
                return;
            case 15:
                NPO npo5 = (NPO) obj;
                if (NPO.A07(npo5)) {
                    AbstractC44810L6p.A19(this, this.A00);
                    ((Observer) this.A01).onChanged(npo5.A01);
                    return;
                }
                return;
            case 16:
                npo = (NPO) obj;
                break;
            case 17:
                npo = (NPO) obj;
                zA05 = NPO.A05(npo);
                if (!zA05) {
                    return;
                }
                AbstractC44810L6p.A19(this, this.A00);
                ((Observer) this.A01).onChanged(npo);
                return;
            case 18:
                npo = (NPO) obj;
                if (!NPO.A05(npo)) {
                    zA05 = NPO.A07(npo);
                    if (!zA05) {
                    }
                }
                AbstractC44810L6p.A19(this, this.A00);
                ((Observer) this.A01).onChanged(npo);
                return;
            case 19:
                NPO npo6 = (NPO) obj;
                C24750yX.A0G(npo6, 0);
                if (NPO.A07(npo6) || NPO.A05(npo6)) {
                    AbstractC44810L6p.A19(this, this.A01);
                }
                ((Observer) this.A00).onChanged(npo6);
                return;
            default:
                return;
        }
    }

    public C48897Nct(Object obj, Object obj2, int i) {
        this.f2865$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }
}
