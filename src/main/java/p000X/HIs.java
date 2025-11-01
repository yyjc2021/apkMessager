package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes7.dex */
public final class HIs extends C0L1 implements C08T {

    /* renamed from: $t */
    public final int f2082$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public HIs(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f2082$t = i;
        switch (i) {
            case 0:
                cls = C34447GSv.class;
                str = "logBlockOnMessengerConfirmed(Lcom/facebook/messaging/model/threadkey/ThreadKey;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXEntryPoint;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSourceType;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXSource;Ljava/lang/Long;)V";
                i2 = 0;
                i3 = 7;
                str2 = "logBlockOnMessengerConfirmed";
                break;
            case 1:
                cls = C34447GSv.class;
                str = "logUnblockOnMessengerConfirmed(Lcom/facebook/messaging/model/threadkey/ThreadKey;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXEntryPoint;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSourceType;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXSource;Ljava/lang/Long;)V";
                i2 = 0;
                i3 = 7;
                str2 = "logUnblockOnMessengerConfirmed";
                break;
            case 2:
                cls = C34447GSv.class;
                str = "logBlockOnMessengerSucceeded(Lcom/facebook/messaging/model/threadkey/ThreadKey;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXEntryPoint;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSourceType;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXSource;Ljava/lang/Long;)V";
                i2 = 0;
                i3 = 7;
                str2 = "logBlockOnMessengerSucceeded";
                break;
            case 3:
                cls = C34447GSv.class;
                str = "logUnblockOnMessengerSucceeded(Lcom/facebook/messaging/model/threadkey/ThreadKey;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXEntryPoint;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSourceType;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXSource;Ljava/lang/Long;)V";
                i2 = 0;
                i3 = 7;
                str2 = "logUnblockOnMessengerSucceeded";
                break;
            case 4:
                cls = GSU.class;
                str = "logNotReadyToBlockRestrictBottomSheetShown(Lcom/facebook/auth/usersession/FbUserSession;Ljava/lang/String;Lcom/facebook/messaging/model/threadkey/ThreadKey;JLcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsEntryPoint;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSource;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSourceType;)V";
                i2 = 0;
                i3 = 7;
                str2 = "logNotReadyToBlockRestrictBottomSheetShown";
                break;
            default:
                cls = GSU.class;
                str = "logNotReadyToBlockRestrictBottomSheetNotNow(Lcom/facebook/auth/usersession/FbUserSession;Ljava/lang/String;Lcom/facebook/messaging/model/threadkey/ThreadKey;JLcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsEntryPoint;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSource;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSourceType;)V";
                i2 = 0;
                i3 = 7;
                str2 = "logNotReadyToBlockRestrictBottomSheetNotNow";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0043, code lost:
    
        if (p000X.C0JZ.A00(r3) != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0045, code lost:
    
        if (r8 != null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0047, code lost:
    
        r8 = p000X.GSU.A00(r4).A00(r6, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x004f, code lost:
    
        r3.A08(r8, com.mapbox.mapboxsdk.style.layers.Property.SYMBOL_Z_ORDER_SOURCE);
        r3.A08(r5, "entry_point");
        r3.A00.A69("source_owner", 0);
        r3.A0C("thread_id", p000X.GSU.A03(r11));
        p000X.ECH.A1E(r3, r0);
        r3.A0C(com.facebook.proxygen.TraceFieldType.RequestID, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0076, code lost:
    
        if (r9 != null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0078, code lost:
    
        p000X.GSU.A04(r4);
        r9 = p000X.GR6.A00(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007f, code lost:
    
        r3.A08(r9, "source_type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bd, code lost:
    
        if (p000X.C0JZ.A00(r3) != false) goto L36;
     */
    @Override // p000X.C08T
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        EnumC32520FNw enumC32520FNw;
        C56332fO c56332fOA0I;
        FbUserSession fbUserSession;
        String str;
        ThreadKey threadKey;
        long jA07;
        FOX fox;
        FOI foiA00;
        EnumC32520FNw enumC32520FNwA00;
        GSU gsu;
        switch (this.f2082$t) {
            case 0:
                ThreadKey threadKey2 = (ThreadKey) obj;
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                FNA fna = (FNA) obj4;
                enumC32520FNw = (EnumC32520FNw) obj5;
                EnumC32502FMu enumC32502FMu = (EnumC32502FMu) obj6;
                Long l = (Long) obj7;
                AbstractC93764aE.A0k(1, str2, fna, enumC32520FNw);
                C34447GSv c34447GSv = (C34447GSv) this.receiver;
                c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c34447GSv.A01), C18M.A00(1712)), 99);
                if (C0JZ.A00(c56332fOA0I)) {
                    ECI.A1F(c56332fOA0I, fna);
                    c56332fOA0I.A0C("other_user_id", str2);
                    c56332fOA0I.A0C(Property.SYMBOL_Z_ORDER_SOURCE, C34447GSv.A03(threadKey2, c34447GSv, enumC32502FMu));
                    c56332fOA0I.A0C("thread_id", C34447GSv.A04(threadKey2, l));
                    c56332fOA0I.A0C(TraceFieldType.RequestID, str3);
                    c56332fOA0I.A0C("source_type", enumC32520FNw.name());
                    c56332fOA0I.Beo();
                    break;
                }
                break;
            case 1:
                ThreadKey threadKey3 = (ThreadKey) obj;
                String str4 = (String) obj2;
                String str5 = (String) obj3;
                FNA fna2 = (FNA) obj4;
                enumC32520FNw = (EnumC32520FNw) obj5;
                EnumC32502FMu enumC32502FMu2 = (EnumC32502FMu) obj6;
                Long l2 = (Long) obj7;
                AbstractC93764aE.A0k(1, str4, fna2, enumC32520FNw);
                C34447GSv c34447GSv2 = (C34447GSv) this.receiver;
                c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c34447GSv2.A01), C18M.A00(1717)), 109);
                if (C0JZ.A00(c56332fOA0I)) {
                    ECI.A1F(c56332fOA0I, fna2);
                    C34447GSv.A05(c56332fOA0I, threadKey3, c34447GSv2, enumC32502FMu2, str4);
                    if (str5 == null) {
                        str5 = "";
                    }
                    c56332fOA0I.A0C(TraceFieldType.RequestID, str5);
                    c56332fOA0I.A0B("thread_id", Long.valueOf(AbstractC93754aD.A0A(AbstractC18180ln.A0g(C34447GSv.A04(threadKey3, l2)))));
                    c56332fOA0I.A0C("source_type", enumC32520FNw.name());
                    c56332fOA0I.Beo();
                    break;
                }
                break;
            case 2:
                String str6 = (String) obj2;
                FNA fna3 = (FNA) obj4;
                EnumC32520FNw enumC32520FNw2 = (EnumC32520FNw) obj5;
                AbstractC93764aE.A0k(1, str6, fna3, enumC32520FNw2);
                C34447GSv c34447GSv3 = (C34447GSv) this.receiver;
                c34447GSv3.A0D(enumC32520FNw2, (ThreadKey) obj, fna3, (EnumC32502FMu) obj6, (Long) obj7, str6, (String) obj3);
                break;
            case 3:
                String str7 = (String) obj2;
                FNA fna4 = (FNA) obj4;
                EnumC32520FNw enumC32520FNw3 = (EnumC32520FNw) obj5;
                AbstractC93764aE.A0k(1, str7, fna4, enumC32520FNw3);
                C34447GSv c34447GSv4 = (C34447GSv) this.receiver;
                c34447GSv4.A0E(enumC32520FNw3, (ThreadKey) obj, fna4, (EnumC32502FMu) obj6, (Long) obj7, str7, (String) obj3);
                break;
            case 4:
                fbUserSession = (FbUserSession) obj;
                str = (String) obj2;
                threadKey = (ThreadKey) obj3;
                jA07 = AnonymousClass001.A07(obj4);
                fox = (FOX) obj5;
                foiA00 = (FOI) obj6;
                enumC32520FNwA00 = (EnumC32520FNw) obj7;
                C24750yX.A0I(fbUserSession, str);
                C24750yX.A0G(fox, 4);
                gsu = (GSU) this.receiver;
                c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1776)), 139);
                break;
            default:
                fbUserSession = (FbUserSession) obj;
                str = (String) obj2;
                threadKey = (ThreadKey) obj3;
                jA07 = AnonymousClass001.A07(obj4);
                fox = (FOX) obj5;
                foiA00 = (FOI) obj6;
                enumC32520FNwA00 = (EnumC32520FNw) obj7;
                C24750yX.A0I(fbUserSession, str);
                C24750yX.A0G(fox, 4);
                gsu = (GSU) this.receiver;
                c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1775)), 138);
                break;
        }
        return C0Es.A00;
    }
}
