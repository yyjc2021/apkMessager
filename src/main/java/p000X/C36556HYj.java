package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebook.rsys.netobject.gen.NetObjectApi;
import com.facebook.rsys.netobject.gen.NetObjectSession;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.HYj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36556HYj {
    public NetObjectSession A00;
    public EB3 A01;
    public JTB A02;
    public Integer A03;
    public boolean A04;
    public final C80113nm A05;
    public final C22692Aps A06;
    public final C36557HYk A07;
    public final Integer A08;
    public final Map A0B;
    public final Queue A0D;
    public final C0K4 A0E;
    public final Map A0F;
    public volatile boolean A0G;
    public final Map A0A = C18N.A10();
    public final Map A0C = C18N.A10();
    public final ArrayList A09 = AnonymousClass001.A0t();

    public C36556HYj(C80113nm c80113nm, C22692Aps c22692Aps, Map map, Map map2) {
        this.A05 = c80113nm;
        this.A0B = map;
        this.A0F = map2;
        this.A06 = c22692Aps;
        Integer num = C0RG.A0C;
        this.A03 = num;
        this.A08 = num;
        this.A01 = AbstractC36558HYl.A00(num);
        this.A0E = AnonymousClass016.A00(C0RG.A01, C65152xF.A00);
        this.A07 = new C36557HYk(this);
        this.A0D = new ConcurrentLinkedQueue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(C36556HYj c36556HYj) {
        Function1 function1;
        C185278nW c185278nW;
        UserProfile userProfile;
        Integer num;
        CallParticipant callParticipant;
        UserProfile userProfile2;
        JTB jtb = c36556HYj.A02;
        if (jtb == null || !jtb.A03) {
            Function1 function12 = c36556HYj.A05.A00;
            c185278nW = new C185278nW(c36556HYj.A04);
            function1 = function12;
        } else {
            C80113nm c80113nm = c36556HYj.A05;
            CallModel callModel = (CallModel) HTN.A00(c80113nm).A00(CallModel.class);
            Function1 function13 = c80113nm.A00;
            List<JY6> listA0s = AbstractC12100Xa.A0s(c36556HYj.A0A.values(), new C270717q(new Function1[]{C43842KmE.A00, C43843KmF.A00}, 2));
            ArrayList arrayListA1R = AnonymousClass177.A1R(listA0s);
            for (JY6 jy6 : listA0s) {
                String str = null;
                CallParticipant callParticipantA02 = callModel != null ? C8R2.A02(callModel, jy6.A00()) : null;
                jy6.A01();
                Uri uri = (Uri) c36556HYj.A0F.get(new C23943BRu(jy6.A00, jy6.A00()));
                Bitmap bitmap = (Bitmap) c36556HYj.A0B.get(new C23943BRu(jy6.A00, jy6.A00()));
                String str2 = (callParticipantA02 == null || (userProfile2 = callParticipantA02.userProfile) == null) ? null : userProfile2.name;
                if (!C24750yX.areEqual(jy6.A00(), ((FbUserSessionImpl) ((FbUserSession) c80113nm.A00())).A02) ? !(callParticipantA02 == null || (userProfile = callParticipantA02.userProfile) == null) : !(callModel == null || (callParticipant = callModel.selfParticipant) == null || (userProfile = callParticipant.userProfile) == null)) {
                    str = userProfile.profilePictureUrl;
                }
                int i = jy6.A00;
                long j = jy6.A03;
                String strA00 = jy6.A00();
                int i2 = jy6.A01;
                if (i2 == 0) {
                    num = C0RG.A00;
                } else {
                    if (i2 != 1) {
                        throw new InternalError(AbstractC10760Rg.A0V("unknown value ", i2));
                    }
                    num = C0RG.A01;
                }
                C24750yX.A0G(num, 4);
                C38289IEz c38289IEz = new C38289IEz();
                c38289IEz.A00 = i;
                c38289IEz.A01 = j;
                c38289IEz.A06 = strA00;
                c38289IEz.A04 = num;
                c38289IEz.A03 = uri;
                c38289IEz.A02 = bitmap;
                c38289IEz.A05 = str2;
                c38289IEz.A07 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA1R.add(c38289IEz);
            }
            JTB jtb2 = c36556HYj.A02;
            int i3 = jtb2 != null ? jtb2.A00 : 0;
            C185438nn c185438nn = new C185438nn();
            c185438nn.A01 = arrayListA1R;
            c185438nn.A00 = i3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c185278nW = c185438nn;
            function1 = function13;
        }
        function1.invoke(c185278nW);
    }

    public static final void A01(C36556HYj c36556HYj, Function1 function1) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Map map = c36556HYj.A0A;
        Collection collectionValues = map.values();
        ArrayList<JY6> arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj : collectionValues) {
            if (AbstractC165627oS.A1Z(obj, function1)) {
                arrayListA0t2.add(obj);
            }
        }
        for (JY6 jy6 : arrayListA0t2) {
            NetObjectSession netObjectSession = c36556HYj.A00;
            if (netObjectSession != null) {
                netObjectSession.destroyObject(jy6.A03);
            }
            c36556HYj.A0B.remove(new C23943BRu(jy6.A00, jy6.A00()));
            C18N.A1R(arrayListA0t, jy6.A03);
        }
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            map.remove(Long.valueOf(ECI.A07(it)));
        }
    }

    public final void A02(Function1 function1) {
        NetObjectApi netObjectApi;
        CryptoE2eeModel cryptoE2eeModel;
        NetObjectSession netObjectSession = this.A00;
        if (netObjectSession != null) {
            ((Handler) this.A0E.getValue()).post(new KV8(netObjectSession, function1));
            return;
        }
        InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) C8S7.A01.invoke(this.A05.A04);
        if (interfaceC186928qq != null) {
            InterfaceC881448s interfaceC881448s = NetObjectApi.CONVERTER;
            C24750yX.A0D(interfaceC881448s);
            netObjectApi = (NetObjectApi) interfaceC186928qq.AZE(interfaceC881448s);
        } else {
            netObjectApi = null;
        }
        if (function1 != null) {
            Queue queue = this.A0D;
            synchronized (queue) {
                queue.add(function1);
            }
        }
        if (this.A0G || interfaceC186928qq == null || netObjectApi == null) {
            return;
        }
        this.A0G = true;
        AbstractC186988qx abstractC186988qxAZP = interfaceC186928qq.AZP();
        this.A07.execute(new C38997IeR(netObjectApi, this, (abstractC186988qxAZP == null || (cryptoE2eeModel = (CryptoE2eeModel) AbstractC186988qx.A04(CryptoE2eeModel.CONVERTER, abstractC186988qxAZP)) == null || cryptoE2eeModel.mode != 2) ? false : true), 0L);
    }
}
