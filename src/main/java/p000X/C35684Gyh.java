package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gyh */
/* loaded from: classes7.dex */
public final class C35684Gyh implements MailboxCallback {

    /* renamed from: $t */
    public final int f1994$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public C35684Gyh(C1070751e c1070751e, C877146l c877146l, Number number, String str, int i, int i2) {
        this.f1994$t = i2;
        this.A01 = c877146l;
        this.A00 = i;
        if (4 - i2 != 0) {
            this.A03 = c1070751e;
            this.A02 = number;
            this.A04 = str;
        } else {
            this.A02 = c1070751e;
            this.A04 = str;
            this.A03 = number;
        }
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        GJ3 gj3;
        Object obj2;
        Object objA0D;
        Mailbox mailbox;
        NotificationScope notificationScopeA00;
        Object obj3;
        String str;
        int i;
        Mailbox mailbox2;
        NotificationScope notificationScopeA002;
        Object obj4;
        String str2;
        boolean z;
        int i2;
        switch (this.f1994$t) {
            case 0:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                Object obj5 = mailboxNullable.value;
                gj3 = (GJ3) this.A03;
                objA0D = C273418w.A0D(gj3.A02);
                if (obj5 != null) {
                    ((GDB) objA0D).A01(this.A00);
                    G8Y g8y = (G8Y) this.A02;
                    if (g8y == null || !g8y.A00(this.A04)) {
                        obj2 = mailboxNullable.value;
                        if (obj2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        ImmutableList immutableListA01 = GSq.A01(obj2);
                        G4A g4a = (G4A) this.A01;
                        ImmutableList immutableListA00 = GJ3.A00(gj3, immutableListA01);
                        GKT.A00(g4a.A01, g4a.A02, g4a.A03, immutableListA00, g4a.A04, g4a.A00);
                        return;
                    }
                    return;
                }
                ((GDB) objA0D).A00(this.A00);
                return;
            case 1:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable2, 0);
                Object obj6 = mailboxNullable2.value;
                gj3 = (GJ3) this.A03;
                C273418w c273418w = gj3.A02;
                if (obj6 == null) {
                    objA0D = C273418w.A0D(c273418w);
                    ((GDB) objA0D).A00(this.A00);
                    return;
                }
                ((GDB) C273418w.A0D(c273418w)).A01(this.A00);
                G8Y g8y2 = (G8Y) this.A02;
                if (g8y2 == null || !g8y2.A00(this.A04)) {
                    obj2 = mailboxNullable2.value;
                    if (obj2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ImmutableList immutableListA012 = GSq.A01(obj2);
                    G4A g4a2 = (G4A) this.A01;
                    ImmutableList immutableListA002 = GJ3.A00(gj3, immutableListA012);
                    GKT.A00(g4a2.A01, g4a2.A02, g4a2.A03, immutableListA002, g4a2.A04, g4a2.A00);
                    return;
                }
                return;
            case 2:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable3, 0);
                Object obj7 = mailboxNullable3.value;
                gj3 = (GJ3) this.A03;
                C273418w c273418w2 = gj3.A02;
                if (obj7 == null) {
                    objA0D = C273418w.A0D(c273418w2);
                    ((GDB) objA0D).A00(this.A00);
                    return;
                }
                ((GDB) C273418w.A0D(c273418w2)).A01(this.A00);
                G8Y g8y3 = (G8Y) this.A02;
                if (g8y3 == null || !g8y3.A00(this.A04)) {
                    obj2 = mailboxNullable3.value;
                    if (obj2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ImmutableList immutableListA0122 = GSq.A01(obj2);
                    G4A g4a22 = (G4A) this.A01;
                    ImmutableList immutableListA0022 = GJ3.A00(gj3, immutableListA0122);
                    GKT.A00(g4a22.A01, g4a22.A02, g4a22.A03, immutableListA0022, g4a22.A04, g4a22.A00);
                    return;
                }
                return;
            case 3:
                if (AnonymousClass001.A1U(obj)) {
                    Fff fff = (Fff) this.A03;
                    if (ECG.A1Z(C273418w.A0B(((C32928FfJ) C273418w.A0D(fff.A05)).A03), C1DM.A3K)) {
                        ((GQW) C273418w.A0D(fff.A06)).A02();
                    }
                    String strA00 = C2PO.A00((ThreadSummary) this.A02);
                    C273418w.A0G(fff.A03);
                    C82653sT.A06(this.A04, strA00, this.A00);
                    return;
                }
                return;
            case 4:
                Mailbox mailbox3 = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                String strA1G = ECF.A1G(C877146l.A00, 42);
                NotificationScope notificationScopeA003 = ECO.A00(mailbox3.getSessionedNotificationCenterCallbackManager(), this, strA1G, 13);
                ECF.A1U(notificationScopeA003, this.A02, strA1G);
                MailboxSDKJNI.dispatchVOOOOOO(96, mailbox3, this.A04, this.A03, null, null, notificationScopeA003);
                return;
            case 5:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                String strA1G2 = ECF.A1G(C877146l.A00, 3);
                notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 25);
                ECF.A1U(notificationScopeA00, this.A03, strA1G2);
                obj3 = this.A02;
                str = this.A04;
                i = 41;
                MailboxSDKJNI.dispatchVOOOO(i, mailbox, obj3, str, notificationScopeA00);
                return;
            case 6:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                String strA1G3 = ECF.A1G(C877146l.A00, 35);
                notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G3, 26);
                ECF.A1U(notificationScopeA00, this.A03, strA1G3);
                obj3 = this.A02;
                str = this.A04;
                i = 42;
                MailboxSDKJNI.dispatchVOOOO(i, mailbox, obj3, str, notificationScopeA00);
                return;
            case 7:
                mailbox2 = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                String strA1G4 = ECF.A1G(C877146l.A00, 4);
                notificationScopeA002 = ECO.A00(mailbox2.getSessionedNotificationCenterCallbackManager(), this, strA1G4, 27);
                ECF.A1U(notificationScopeA002, this.A03, strA1G4);
                obj4 = this.A02;
                str2 = this.A04;
                z = true;
                i2 = 43;
                MailboxSDKJNI.dispatchVOOOOZ(i2, mailbox2, obj4, str2, notificationScopeA002, z);
                return;
            case 8:
                mailbox2 = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                String strA1G5 = ECF.A1G(C877146l.A00, 36);
                notificationScopeA002 = ECO.A00(mailbox2.getSessionedNotificationCenterCallbackManager(), this, strA1G5, 28);
                ECF.A1U(notificationScopeA002, this.A03, strA1G5);
                obj4 = this.A02;
                str2 = this.A04;
                z = true;
                i2 = 44;
                MailboxSDKJNI.dispatchVOOOOZ(i2, mailbox2, obj4, str2, notificationScopeA002, z);
                return;
            case 9:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                String strA1G6 = ECF.A1G(C877146l.A00, 23);
                notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G6, 29);
                ECF.A1U(notificationScopeA00, this.A03, strA1G6);
                obj3 = this.A02;
                str = this.A04;
                i = 45;
                MailboxSDKJNI.dispatchVOOOO(i, mailbox, obj3, str, notificationScopeA00);
                return;
            case 10:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                String strA1G7 = ECF.A1G(C877146l.A00, 39);
                notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G7, 30);
                ECF.A1U(notificationScopeA00, this.A03, strA1G7);
                obj3 = this.A02;
                str = this.A04;
                i = 46;
                MailboxSDKJNI.dispatchVOOOO(i, mailbox, obj3, str, notificationScopeA00);
                return;
            case 11:
                AbstractC1070851f.A06(this.A00);
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                C30184ECb c30184ECbA00 = C30184ECb.A00(this, 12);
                L7B l7b = C1070651d.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0R, 0, 0, "MCAMailboxSearch", "MetaAITypeaheadStatusForQuery", c30184ECbA00);
                return;
            default:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, false, 0, 1, null, (PrivacyContext) this.A03, "MCAMailboxSearchAiBots", "IssueMetaAITypeaheadSearchQuery", C30184ECb.A00(this, 19));
                return;
        }
    }

    public C35684Gyh(Object obj, Object obj2, Object obj3, String str, int i, int i2) {
        this.f1994$t = i2;
        this.A03 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
        this.A04 = str;
        this.A00 = i;
    }
}
