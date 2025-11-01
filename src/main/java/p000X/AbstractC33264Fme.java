package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.links.api.VideoChatLinkRingableParticipant;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fme */
/* loaded from: classes7.dex */
public abstract class AbstractC33264Fme {
    public static final C32033Ext A00(FbUserSession fbUserSession, C41681s6 c41681s6, C31775EtA c31775EtA, C34025G0s c34025G0s, C8JM c8jm, C185128nE c185128nE, MigColorScheme migColorScheme, String str, boolean z) {
        C31856EuV c31856EuVA05 = C32033Ext.A05(c41681s6);
        List listAwE = c31775EtA.A01.AwE();
        if (listAwE == null) {
            listAwE = C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listAwE) {
            if (!((VideoChatLinkRingableParticipant) obj).A00.A17.equals(str)) {
                arrayListA0t.add(obj);
            }
        }
        List listBBB = c31775EtA.A01.BBB();
        if (listBBB == null) {
            listBBB = C17700kr.A00;
        }
        ArrayList arrayListA1S = AnonymousClass177.A1S(listBBB);
        Iterator it = listBBB.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            C2N6.A07(userA0Z, "user");
            VideoChatLinkRingableParticipant videoChatLinkRingableParticipant = new VideoChatLinkRingableParticipant();
            videoChatLinkRingableParticipant.A01 = null;
            videoChatLinkRingableParticipant.A03 = true;
            videoChatLinkRingableParticipant.A02 = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
            C2N6.A07(userA0Z, "user");
            videoChatLinkRingableParticipant.A00 = userA0Z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1S.add(videoChatLinkRingableParticipant);
        }
        ImmutableList immutableListA0d = C18N.A0d(AbstractC12100Xa.A0e(arrayListA0t, arrayListA1S));
        C32033Ext c32033Ext = c31856EuVA05.A01;
        c32033Ext.A03 = immutableListA0d;
        BitSet bitSet = c31856EuVA05.A02;
        bitSet.set(5);
        c32033Ext.A07 = z;
        bitSet.set(3);
        c31856EuVA05.A2C("ringable_user_list_key");
        HRK hrk = c31775EtA.A01;
        c32033Ext.A05 = hrk.B4c();
        bitSet.set(8);
        String str2 = c31775EtA.A07;
        if (str2 == null) {
            str2 = "";
        }
        c32033Ext.A04 = str2;
        bitSet.set(7);
        c32033Ext.A06 = hrk.BVo();
        bitSet.set(2);
        c32033Ext.A09 = false;
        bitSet.set(9);
        c32033Ext.A00 = fbUserSession;
        bitSet.set(1);
        c32033Ext.A08 = false;
        bitSet.set(4);
        c32033Ext.A01 = new C35272GpF(fbUserSession, c41681s6, c31775EtA, c34025G0s, c8jm, c185128nE);
        bitSet.set(6);
        c32033Ext.A02 = migColorScheme;
        bitSet.set(0);
        AbstractC88894Cm.A05(bitSet, c31856EuVA05.A03, 10);
        c31856EuVA05.A0D();
        C32033Ext c32033Ext2 = c31856EuVA05.A01;
        C24750yX.A0C(c32033Ext2);
        return c32033Ext2;
    }
}
