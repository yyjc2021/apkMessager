package p000X;

import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.instagram.common.bloks.payload.BloksACQResources;
import com.instagram.common.bloks.payload.BloksComponentQueryResources;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Hew, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36887Hew extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2185$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C36887Hew(Object obj, Object obj2, Object obj3, Object obj4, String str, int i, boolean z) {
        super(1);
        this.f2185$t = i;
        this.A05 = z;
        this.A03 = obj;
        this.A01 = obj2;
        this.A00 = obj3;
        this.A02 = obj4;
        this.A04 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fc  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        BloksComponentQueryResources bloksComponentQueryResources;
        Runnable runnableC43034KVi;
        if (this.f2185$t != 0) {
            AbstractC36886Hev abstractC36886Hev = (AbstractC36886Hev) obj;
            C24750yX.A0G(abstractC36886Hev, 0);
            if (abstractC36886Hev instanceof C36965HgF) {
                try {
                    if (this.A05 && (bloksComponentQueryResources = ((C36965HgF) abstractC36886Hev).A00) != null) {
                        C36738HcQ c36738HcQ = (C36738HcQ) this.A03;
                        Map map = (Map) this.A01;
                        InterfaceC44482KxO interfaceC44482KxO = (InterfaceC44482KxO) this.A00;
                        List list = bloksComponentQueryResources.asyncComponentQueries;
                        if (list != null && !list.isEmpty()) {
                            List<BloksACQResources> list2 = bloksComponentQueryResources.asyncComponentQueries;
                            C24750yX.A0B(list2);
                            for (BloksACQResources bloksACQResources : list2) {
                                LinkedHashMap linkedHashMapA10 = C18N.A10();
                                Map map2 = bloksACQResources.consumedParams;
                                if (map2 != null) {
                                    Iterator itA12 = AnonymousClass001.A12(map2);
                                    while (itA12.hasNext()) {
                                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                        linkedHashMapA10.put(entryA13.getKey(), map.get(entryA13.getValue()));
                                    }
                                }
                                String str = bloksACQResources.appId;
                                C24750yX.A0B(str);
                                Set set = bloksACQResources.cacheKeys;
                                Long l = bloksACQResources.cacheTtl;
                                C24750yX.A0B(l);
                                c36738HcQ.A03(LEF.A03, interfaceC44482KxO, str, linkedHashMapA10, set, l.longValue(), true, false);
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                    ((C36738HcQ) this.A03).A04(C0RG.A0C, this.A04, (Map) this.A01);
                }
            } else if (abstractC36886Hev instanceof C36890Hez) {
                C36738HcQ.A01((C36738HcQ) this.A03, abstractC36886Hev);
                InterfaceC44482KxO interfaceC44482KxO2 = (InterfaceC44482KxO) this.A00;
                if (interfaceC44482KxO2 != null) {
                    runnableC43034KVi = new RunnableC43033KVh((C36880Hep) this.A02, interfaceC44482KxO2);
                    if (C24750yX.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                        C36738HcQ.A0E.post(runnableC43034KVi);
                    } else {
                        runnableC43034KVi.run();
                    }
                }
            } else if (abstractC36886Hev instanceof C39367Ino) {
                C36738HcQ.A01((C36738HcQ) this.A03, abstractC36886Hev);
            } else {
                if (!(abstractC36886Hev instanceof C39368Inp)) {
                    throw C18N.A16();
                }
                C36738HcQ.A01((C36738HcQ) this.A03, abstractC36886Hev);
                InterfaceC44482KxO interfaceC44482KxO3 = (InterfaceC44482KxO) this.A00;
                if (interfaceC44482KxO3 != null) {
                    runnableC43034KVi = new RunnableC43034KVi(abstractC36886Hev, interfaceC44482KxO3);
                    if (C24750yX.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                    }
                }
            }
        } else {
            String str2 = (String) obj;
            boolean z = this.A05;
            C2J8 c2j8A01 = AnonymousClass804.A01((AnonymousClass804) this.A03);
            if (z) {
                c2j8A01.A0V((C2ON) this.A00, (FbUserSession) this.A01, (ThreadKey) this.A02, "write_with_ai_undo_button", this.A04, str2, 24);
            } else {
                c2j8A01.A0d((C2ON) this.A00, (ThreadKey) this.A02, "write_with_ai_undo_button", this.A04, str2, 24);
            }
        }
        return C0Es.A00;
    }
}
