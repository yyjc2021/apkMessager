package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fdf */
/* loaded from: classes7.dex */
public final class C32867Fdf {
    public C1Ae A00;
    public C273418w A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC36419HRz A00(FbUserSession fbUserSession, InterfaceC36267HLt interfaceC36267HLt, Object obj) {
        C34803Gfa c34803Gfa;
        InterfaceC36422HSc interfaceC36422HSc;
        EnumC32524FOa enumC32524FOa;
        InterfaceC36422HSc interfaceC36422HSc2;
        Integer num;
        Integer num2;
        boolean z;
        boolean z2;
        boolean zA0V = C24750yX.A0V(fbUserSession, obj);
        if (obj instanceof User) {
            User user = (User) obj;
            C24750yX.A0G(user, zA0V ? 1 : 0);
            boolean z3 = interfaceC36267HLt instanceof C34794GfR;
            if (!z3 || ((C34794GfR) interfaceC36267HLt).A01 != EnumC32537FOn.A0B) {
                enumC32524FOa = EnumC32524FOa.UNIVERSAL_SEARCH_MORE_PEOPLE_RESULT;
                if (!z3) {
                    interfaceC36422HSc2 = EnumC32537FOn.A02;
                }
                if (z3) {
                    C24750yX.A0F(((C34794GfR) interfaceC36267HLt).A00);
                }
                C34078G3q c34078G3q = (C34078G3q) C273418w.A0D(this.A01);
                num = C0RG.A00;
                C56K c56kB6u = ((DefaultPresenceManager) ((C46M) c34078G3q.A02.get())).B6u(user.A0n, -1);
                GJC gjcA00 = GJC.A00(enumC32524FOa, interfaceC36422HSc2, user, num);
                num2 = c56kB6u.A06;
                if (num2 != num) {
                    z = (c56kB6u.A02 & 12) != 0;
                }
                gjcA00.A07 = z;
                if (num2 != num) {
                    z2 = (c56kB6u.A02 & 2) != 0;
                }
                gjcA00.A08 = z2;
                gjcA00.A06 = C18O.A1W(num2, num);
                gjcA00.A05 = c56kB6u.A07;
                return new EYC(gjcA00);
            }
            enumC32524FOa = EnumC32524FOa.UNIVERSAL_SEARCH_RESULT;
            interfaceC36422HSc2 = ((C34794GfR) interfaceC36267HLt).A01;
            C24750yX.A0F(interfaceC36422HSc2);
            if (z3) {
            }
            C34078G3q c34078G3q2 = (C34078G3q) C273418w.A0D(this.A01);
            num = C0RG.A00;
            C56K c56kB6u2 = ((DefaultPresenceManager) ((C46M) c34078G3q2.A02.get())).B6u(user.A0n, -1);
            GJC gjcA002 = GJC.A00(enumC32524FOa, interfaceC36422HSc2, user, num);
            num2 = c56kB6u2.A06;
            if (num2 != num) {
            }
            gjcA002.A07 = z;
            if (num2 != num) {
            }
            gjcA002.A08 = z2;
            gjcA002.A06 = C18O.A1W(num2, num);
            gjcA002.A05 = c56kB6u2.A07;
            return new EYC(gjcA002);
        }
        if (obj instanceof ThreadSummary) {
            ThreadSummary threadSummary = (ThreadSummary) obj;
            if (interfaceC36267HLt instanceof C34794GfR) {
                interfaceC36422HSc = ((C34794GfR) interfaceC36267HLt).A01;
                C24750yX.A0F(interfaceC36422HSc);
            } else {
                interfaceC36422HSc = EnumC32537FOn.A02;
            }
            return C34078G3q.A00(fbUserSession, FOZ.SEARCH_RESULT, null, (C34078G3q) C273418w.A0D(this.A01), threadSummary, interfaceC36422HSc, false);
        }
        if (obj instanceof PlatformSearchData) {
            PlatformSearchData platformSearchData = (PlatformSearchData) obj;
            C24750yX.A0G(platformSearchData, zA0V ? 1 : 0);
            InterfaceC36422HSc interfaceC36422HSc3 = interfaceC36267HLt instanceof C34794GfR ? ((C34794GfR) interfaceC36267HLt).A01 : EnumC32537FOn.A0Q;
            FOY foy = FOY.PLATFORM_SEARCH;
            EYB eyb = new EYB();
            eyb.A01 = platformSearchData;
            eyb.A00 = foy;
            eyb.A02 = interfaceC36422HSc3;
            c34803Gfa = eyb;
        } else if (obj instanceof MessageSearchThreadModel) {
            MessageSearchThreadModel messageSearchThreadModel = (MessageSearchThreadModel) obj;
            FhC fhC = (FhC) ((C34078G3q) C273418w.A0D(this.A01)).A00.get();
            ThreadSummary threadSummary2 = messageSearchThreadModel.A02;
            String strA03 = fhC.A03(fbUserSession, threadSummary2);
            int i = messageSearchThreadModel.A00;
            C34802GfZ c34802GfZ = new C34802GfZ();
            c34802GfZ.A00 = i;
            c34802GfZ.A01 = threadSummary2;
            c34802GfZ.A02 = strA03;
            c34803Gfa = c34802GfZ;
        } else {
            if (!(obj instanceof MessageSearchMessageModel)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                AnonymousClass001.A1D(obj, "unexpected rowData of type: ", sbA0k);
                String string = sbA0k.toString();
                C18960nH.A0F("MessagingSearchRowCreator", string);
                throw AnonymousClass001.A0L(string);
            }
            MessageSearchMessageModel messageSearchMessageModel = (MessageSearchMessageModel) obj;
            C24750yX.A0G(messageSearchMessageModel, zA0V ? 1 : 0);
            C34078G3q c34078G3q3 = (C34078G3q) C273418w.A0D(this.A01);
            String str = messageSearchMessageModel.A0D;
            if (str == null) {
                str = "";
            }
            String str2 = messageSearchMessageModel.A0C;
            if (str2 == null) {
                str2 = "";
            }
            String strA032 = ((C2VJ) c34078G3q3.A01.get()).A03(messageSearchMessageModel.A00 * 1000);
            String str3 = messageSearchMessageModel.A08;
            ImmutableList immutableList = messageSearchMessageModel.A03;
            boolean z4 = messageSearchMessageModel.A0H;
            boolean z5 = messageSearchMessageModel.A0G;
            C34803Gfa c34803Gfa2 = new C34803Gfa();
            c34803Gfa2.A03 = str;
            c34803Gfa2.A00 = C53512a1.A02(C18N.A0a(str2));
            c34803Gfa2.A04 = strA032;
            c34803Gfa2.A02 = str3;
            c34803Gfa2.A01 = immutableList;
            c34803Gfa2.A06 = z4;
            c34803Gfa2.A05 = z5;
            c34803Gfa = c34803Gfa2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c34803Gfa;
    }
}
