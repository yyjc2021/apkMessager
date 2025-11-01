package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.GroupPollingInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Ox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196789Ox extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22326Ajn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21988Adl A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AEC A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Capabilities A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    public C196789Ox() {
        super("PollAdminMessageComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009c  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        GroupPollingInfoProperties groupPollingInfoProperties;
        boolean z;
        C195149In c195149In;
        String str;
        String str2;
        FbUserSession fbUserSession = this.A00;
        AEC aec = this.A04;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        InterfaceC21988Adl interfaceC21988Adl = this.A03;
        Capabilities capabilities = this.A05;
        boolean z2 = this.A06;
        InterfaceC22326Ajn interfaceC22326Ajn = this.A02;
        boolean zA0U = C24750yX.A0U(c41681s6, fbUserSession);
        int iA0A = AbstractC165627oS.A0A(aec, interfaceC187048r6, 2);
        C24750yX.A0G(interfaceC21988Adl, 4);
        C24750yX.A0G(capabilities, 5);
        C24750yX.A0G(interfaceC22326Ajn, 7);
        Message message = aec.A00.A03;
        C24750yX.A0B(message);
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        if (genericAdminMessageInfo != null) {
            GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
            if (genericAdminMessageExtensibleData == null) {
                genericAdminMessageExtensibleData = null;
            }
            groupPollingInfoProperties = (GroupPollingInfoProperties) genericAdminMessageExtensibleData;
        } else {
            groupPollingInfoProperties = null;
        }
        String strA13 = AbstractC93734aB.A13(message);
        if (strA13 == null || strA13.length() == 0 || groupPollingInfoProperties == null) {
            C8ZV c8zv = new C8ZV(c41681s6, new C8ZU());
            C8ZU c8zu = c8zv.A01;
            c8zu.A00 = fbUserSession;
            BitSet bitSet = c8zv.A02;
            bitSet.set(1);
            c8zu.A02 = new C8ZT(null, null, null, C41681s6.A00(c41681s6).getString(2132018088), true);
            bitSet.set(iA0A);
            c8zu.A01 = interfaceC187048r6;
            bitSet.set(2);
            c8zu.A04 = capabilities;
            bitSet.set(zA0U ? 1 : 0);
            return c8zv.A2N();
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, zA0U ? 1 : 0);
        c26uA01.A1B(2);
        boolean z3 = !z2;
        C8ZV c8zv2 = new C8ZV(c41681s6, new C8ZU());
        C8ZU c8zu2 = c8zv2.A01;
        c8zu2.A00 = fbUserSession;
        BitSet bitSet2 = c8zv2.A02;
        bitSet2.set(1);
        String string = C41681s6.A00(c41681s6).getResources().getString(2132018095);
        A7l a7l = new A7l(groupPollingInfoProperties, interfaceC21988Adl, 11);
        if (capabilities.A00(36)) {
            z = z3;
        }
        c8zu2.A02 = new C8ZT(null, a7l, string, strA13, z);
        bitSet2.set(iA0A);
        c8zu2.A01 = interfaceC187048r6;
        bitSet2.set(2);
        c8zu2.A04 = capabilities;
        bitSet2.set(zA0U ? 1 : 0);
        c26uA01.A2O(c8zv2);
        if (!aec.A02 || (str = groupPollingInfoProperties.A02) == null || str.length() == 0 || (str2 = groupPollingInfoProperties.A03) == null || str2.length() == 0) {
            c195149In = null;
        } else {
            C9P7 c9p7 = new C9P7();
            c195149In = new C195149In(c9p7, c41681s6, zA0U ? 1 : 0, zA0U ? 1 : 0);
            c195149In.A03 = new String[]{"capabilities", "fbUserSession", "item", "listener", "messageListClickListener", "properties", "shouldEnableButton", "theme"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(8);
            c195149In.A02 = bitSetA1D;
            c195149In.A01 = c9p7;
            c195149In.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c9p7.A00 = fbUserSession;
            bitSetA1D.set(1);
            c9p7.A05 = aec;
            bitSetA1D.set(2);
            c9p7.A01 = interfaceC187048r6;
            bitSetA1D.set(7);
            c9p7.A02 = groupPollingInfoProperties;
            bitSetA1D.set(5);
            c9p7.A04 = interfaceC21988Adl;
            bitSetA1D.set(iA0A);
            c9p7.A03 = interfaceC22326Ajn;
            bitSetA1D.set(4);
            c9p7.A07 = z2;
            bitSetA1D.set(6);
            c9p7.A06 = capabilities;
            bitSetA1D.set(zA0U ? 1 : 0);
        }
        c26uA01.A2O(c195149In);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A00, this.A04, this.A03, this.A02, Boolean.valueOf(this.A06), this.A01};
    }
}
