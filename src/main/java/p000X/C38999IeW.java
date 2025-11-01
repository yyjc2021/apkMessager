package p000X;

import android.graphics.Bitmap;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.rsys.netobject.gen.NetObjectPeerMetadata;
import com.facebook.rsys.netobject.gen.NetObjectSession;
import com.facebook.rsys.netobject.gen.NetObjectSessionListener;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.IeW */
/* loaded from: classes8.dex */
public final class C38999IeW extends NetObjectSessionListener {
    public final /* synthetic */ NetObjectSession A00;
    public final /* synthetic */ C36556HYj A01;

    public C38999IeW(NetObjectSession netObjectSession, C36556HYj c36556HYj) {
        this.A01 = c36556HYj;
        this.A00 = netObjectSession;
    }

    @Override // com.facebook.rsys.netobject.gen.NetObjectSessionListener
    public void onChanged(ArrayList arrayList, ArrayList arrayList2) {
        Integer num;
        boolean z;
        boolean zA0V = C24750yX.A0V(arrayList, arrayList2);
        C36556HYj c36556HYj = this.A01;
        Iterator it = arrayList2.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            long jA07 = ECI.A07(it);
            Long lValueOf = Long.valueOf(jA07);
            Map map = c36556HYj.A0A;
            boolean zContainsKey = map.containsKey(lValueOf);
            C78333kU c78333kU = C78333kU.A00;
            if (zContainsKey) {
                c78333kU.A03("LmsRtssController", AbstractC10760Rg.A0W("carousel_item destroyed ", jA07));
                JY6 jy6 = (JY6) map.get(lValueOf);
                map.remove(lValueOf);
                if (jy6 != null) {
                    c36556HYj.A0B.remove(new C23943BRu(jy6.A00, jy6.A00()));
                }
                z2 = true;
            } else {
                c78333kU.A03("LmsRtssController", AbstractC10760Rg.A0W("unknown type for networkId ", jA07));
            }
        }
        NetObjectSession netObjectSession = this.A00;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            long jA072 = ECI.A07(it2);
            int typeId = netObjectSession.getTypeId(jA072);
            if (typeId == zA0V) {
                num = C0RG.A00;
            } else if (typeId != 2) {
                C78333kU.A00.A03("LmsRtssController", AbstractC10760Rg.A0V("unknown type ", typeId));
            } else {
                num = C0RG.A01;
            }
            if (num.intValue() != zA0V) {
                JTB jtb = c36556HYj.A02;
                if (jtb == null) {
                    long jCreateObjectWithTypeId = netObjectSession.createObjectWithTypeId(C0RG.A00.intValue() != 0 ? 2 : 1);
                    JTB jtb2 = new JTB();
                    jtb2.A01 = jCreateObjectWithTypeId;
                    jtb2.A02 = netObjectSession;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c36556HYj.A02 = jtb2;
                    z = false;
                } else {
                    boolean z3 = jtb.A03;
                    z = true;
                    if (z3 != zA0V) {
                        z = false;
                        if (!z3) {
                            C36556HYj.A01(c36556HYj, new C187868si(c36556HYj, 15));
                        }
                    }
                }
                JTB jtb3 = c36556HYj.A02;
                if (jtb3 != null) {
                    NetObjectSession netObjectSession2 = jtb3.A02;
                    long j = jtb3.A01;
                    jtb3.A00 = netObjectSession2.getIntValue(j, AbstractC22358AkJ.A1Z(C0RG.A00.intValue()) ? 1 : 0);
                    jtb3.A03 = netObjectSession2.getBoolValue(j, AbstractC22358AkJ.A1Z(C0RG.A01.intValue()) ? 1 : 0);
                    netObjectSession2.canUpdate(j);
                }
                JTB jtb4 = c36556HYj.A02;
                if (jtb4 != null && jtb4.A03 == zA0V) {
                    c36556HYj.A02(new C22409Al9(19, c36556HYj, z));
                }
            } else {
                Map map2 = c36556HYj.A0A;
                Long lValueOf2 = Long.valueOf(jA072);
                JY6 jy62 = (JY6) map2.get(lValueOf2);
                if (jy62 == null) {
                    JY6 jy63 = new JY6();
                    jy63.A03 = jA072;
                    jy63.A04 = netObjectSession;
                    jy63.A02 = netObjectSession.getUpdateTime(jA072);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    jy63.A01();
                    map2.put(lValueOf2, jy63);
                    Function1 function1 = c36556HYj.A05.A00;
                    C23943BRu c23943BRu = new C23943BRu(jy63.A00, jy63.A00());
                    C185468nq c185468nq = new C185468nq();
                    c185468nq.A00 = c23943BRu;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function1.invoke(c185468nq);
                } else {
                    jy62.A01();
                }
            }
            z2 = true;
        }
        if (z2) {
            C36556HYj.A00(c36556HYj);
        }
    }

    @Override // com.facebook.rsys.netobject.gen.NetObjectSessionListener
    public void onPeerConnected(String str, NetObjectPeerMetadata netObjectPeerMetadata) {
        Bitmap bitmap;
        String str2;
        boolean zA0Q = C24750yX.A0Q(0, str, netObjectPeerMetadata);
        C78333kU c78333kU = C78333kU.A00;
        c78333kU.A03("LmsRtssController", AbstractC10760Rg.A0x("onPeerConnected: id: ", str, " clientVersion: ", netObjectPeerMetadata.clientVersion));
        String str3 = netObjectPeerMetadata.clientVersion;
        Integer num = (str3 == null || str3.equals(ConstantsKt.CAMERA_ID_BACK)) ? C0RG.A01 : str3.equals("2") ? C0RG.A0C : C0RG.A00;
        if (num != C0RG.A00) {
            int iA00 = JFE.A00(num);
            C36556HYj c36556HYj = this.A01;
            if (iA00 < JFE.A00(c36556HYj.A03)) {
                switch (num.intValue()) {
                    case 0:
                        str2 = "UNSUPPORTED_VERSION";
                        break;
                    case 1:
                        str2 = "V1";
                        break;
                    default:
                        str2 = "V2";
                        break;
                }
                c78333kU.A03("LmsRtssController", AbstractC10760Rg.A0Z("setting greatestCommonVersion: ", str2));
                c36556HYj.A03 = num;
                c36556HYj.A01 = AbstractC36558HYl.A00(num);
            }
        }
        C36556HYj c36556HYj2 = this.A01;
        c36556HYj2.A09.add(str);
        Set set = (Set) c36556HYj2.A0C.get(str);
        Set setA1B = set;
        if (set == null) {
            setA1B = AbstractC165607oQ.A1B();
        }
        Map map = c36556HYj2.A0B;
        Set setKeySet = map.keySet();
        ArrayList<C23943BRu> arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : setKeySet) {
            if (C24750yX.areEqual(((C23943BRu) obj).A02, ((FbUserSessionImpl) ((FbUserSession) c36556HYj2.A05.A00())).A02)) {
                arrayListA0t.add(obj);
            }
        }
        for (C23943BRu c23943BRu : arrayListA0t) {
            if (!setA1B.contains(c23943BRu) && (bitmap = (Bitmap) map.get(c23943BRu)) != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                C24750yX.A0F(byteArray);
                List listA07 = C24750yX.A07(str);
                C24750yX.A0G(byteArray, 0);
                C24750yX.A0G(c23943BRu, zA0Q ? 1 : 0);
                ((Handler) c36556HYj2.A0E.getValue()).post(new KY2(c23943BRu, c36556HYj2, listA07, byteArray));
                setA1B.add(c23943BRu);
            }
        }
    }

    @Override // com.facebook.rsys.netobject.gen.NetObjectSessionListener
    public void onPeerDisconnected(String str) {
        C24750yX.A0G(str, 0);
        C78333kU.A00.A03("LmsRtssController", "onPeerDisconnected");
        C36556HYj c36556HYj = this.A01;
        c36556HYj.A09.remove(str);
        c36556HYj.A0C.remove(str);
        C36556HYj.A01(c36556HYj, new C22373AkZ(str, 27));
        C36556HYj.A00(c36556HYj);
    }

    @Override // com.facebook.rsys.netobject.gen.NetObjectSessionListener
    public void onPeerLatencyChanged(String str, long j) {
    }
}
