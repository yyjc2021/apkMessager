package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.GaX, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34499GaX implements View.OnClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C0M4 A03;
    public final /* synthetic */ InterfaceC881248q A04;
    public final /* synthetic */ C185128nE A05;
    public final /* synthetic */ G6C A06;
    public final /* synthetic */ C35465Gsm A07;
    public final /* synthetic */ C31979Ewj A08;
    public final /* synthetic */ G8e A09;
    public final /* synthetic */ MigColorScheme A0A;
    public final /* synthetic */ ImmutableList A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ ScheduledExecutorService A0D;

    public ViewOnClickListenerC34499GaX(View view, FbUserSession fbUserSession, C0M4 c0m4, InterfaceC881248q interfaceC881248q, C185128nE c185128nE, G6C g6c, C35465Gsm c35465Gsm, C31979Ewj c31979Ewj, G8e g8e, MigColorScheme migColorScheme, ImmutableList immutableList, String str, ScheduledExecutorService scheduledExecutorService, int i) {
        this.A08 = c31979Ewj;
        this.A06 = g6c;
        this.A03 = c0m4;
        this.A0B = immutableList;
        this.A04 = interfaceC881248q;
        this.A02 = fbUserSession;
        this.A00 = i;
        this.A0D = scheduledExecutorService;
        this.A0C = str;
        this.A07 = c35465Gsm;
        this.A05 = c185128nE;
        this.A09 = g8e;
        this.A0A = migColorScheme;
        this.A01 = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        ImmutableMap immutableMap;
        ImmutableList immutableList;
        int iA05 = C0DX.A05(333861656);
        C31979Ewj c31979Ewj = this.A08;
        G6C g6c = this.A06;
        C0M4 c0m4 = this.A03;
        ImmutableList immutableList2 = this.A0B;
        InterfaceC89594Fw interfaceC89594Fw = C31979Ewj.A09;
        if (!AbstractC33379FoY.A00(g6c)) {
            FZD fzd = (FZD) c0m4.get();
            C34416GQh c34416GQh = g6c.A0G;
            InboxTrackableItem inboxTrackableItem = c34416GQh.A01;
            String strA1A = c34416GQh.A08;
            boolean z = c34416GQh.A0B;
            if (fzd.A02 && !z) {
                if (C24750yX.areEqual(inboxTrackableItem != null ? inboxTrackableItem.A0D : null, "MONTAGE_AND_ACTIVE_NOW") && (immutableMap = inboxTrackableItem.A08) != null && (strA1A != null || (strA1A = AbstractC165607oQ.A1A(immutableMap, "room_id")) != null)) {
                    C29L c29l = inboxTrackableItem.A06;
                    if (c29l != null) {
                        int iOrdinal = c29l.ordinal();
                        int i = 3;
                        if (iOrdinal != 32) {
                            if (iOrdinal != 33) {
                                i = 6;
                                if (iOrdinal != 34) {
                                    i = Integer.MIN_VALUE;
                                }
                            } else {
                                i = 4;
                            }
                        }
                        FbUserSession fbUserSession = fzd.A00;
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), AbstractC93724aA.A00(417));
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A6X("target_id", C18O.A0c(strA1A));
                            ECJ.A12(c62112rgA0A, "target_type", i);
                            C62112rg.A07(c62112rgA0A, "unit_type", 24);
                            c62112rgA0A.A7f(AbstractC93724aA.A00(940), "");
                            c62112rgA0A.A7f(AbstractC93724aA.A00(1213), String.valueOf(inboxTrackableItem.A02));
                            c62112rgA0A.A0I("conversion_type");
                            c62112rgA0A.A7f(TraceFieldType.RequestID, AbstractC165607oQ.A1A(immutableMap, "ranking_request_id"));
                            if (fzd.A03 && !immutableList2.isEmpty()) {
                                LinkedHashMap linkedHashMapA10 = C18N.A10();
                                Iterator<E> it = immutableList2.iterator();
                                while (it.hasNext()) {
                                    ThreadSummary threadSummaryA0p = ECF.A0p(ECF.A0m(it), C273418w.A0D(fzd.A01));
                                    if (threadSummaryA0p != null && (immutableList = threadSummaryA0p.A1B) != null) {
                                        Iterator<E> it2 = immutableList.iterator();
                                        while (it2.hasNext()) {
                                            ParticipantInfo participantInfo = AbstractC93734aB.A0j(it2).A05;
                                            String str = participantInfo.A0G.f3830id;
                                            if (str != null && !str.equals(((FbUserSessionImpl) fbUserSession).A02)) {
                                                linkedHashMapA10.put(str, participantInfo.A08 == C1CR.A05 ? EnumC1079154t.INSTAGRAM : EnumC1079154t.FACEBOOK);
                                            }
                                        }
                                    }
                                }
                                Set setKeySet = linkedHashMapA10.keySet();
                                C24750yX.A0C(setKeySet);
                                c62112rgA0A.A7u("recipient_ids", AbstractC12100Xa.A0m(setKeySet));
                                Collection collectionValues = linkedHashMapA10.values();
                                C24750yX.A0C(collectionValues);
                                c62112rgA0A.A7u(AbstractC93724aA.A00(1534), AbstractC12100Xa.A0m(collectionValues));
                            }
                            c62112rgA0A.Beo();
                        }
                    }
                }
            }
        }
        InterfaceC881248q interfaceC881248q = this.A04;
        FbUserSession fbUserSession2 = this.A02;
        int i2 = this.A00;
        ScheduledExecutorService scheduledExecutorService = this.A0D;
        C31979Ewj.A06(this.A01, fbUserSession2, interfaceC881248q, this.A05, g6c, this.A07, c31979Ewj, this.A09, this.A0A, immutableList2, this.A0C, scheduledExecutorService, i2);
        C0DX.A0B(-1693699778, iA05);
    }
}
