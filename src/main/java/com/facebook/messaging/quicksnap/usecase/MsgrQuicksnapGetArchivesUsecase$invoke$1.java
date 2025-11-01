package com.facebook.messaging.quicksnap.usecase;

import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapCreationInfo;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC23840wB;
import p000X.AbstractC53813Qbn;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C1519078v;
import p000X.C17700kr;
import p000X.C22559Ane;
import p000X.C24750yX;
import p000X.C47765Mnp;
import p000X.C47R;
import p000X.C5I4;
import p000X.C5I7;
import p000X.FKT;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.quicksnap.usecase.MsgrQuicksnapGetArchivesUsecase$invoke$1", m489f = "MsgrQuicksnapGetArchivesUsecase.kt", i = {0, 0, 0, 0, 0, 0, 0}, m490l = {C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures}, m491m = "invokeSuspend", n = {"quicksnapArchiveList", "serializer", "serverQuicksnapIds", "processingQuicksnaps", "completedQuicksnaps", "destination$iv$iv", "mutationEngineDataModel"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7"})
/* loaded from: classes6.dex */
public final class MsgrQuicksnapGetArchivesUsecase$invoke$1 extends C0NU implements Function3 {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;

    public MsgrQuicksnapGetArchivesUsecase$invoke$1(InterfaceC09350Kg interfaceC09350Kg) {
        super(3, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        MsgrQuicksnapGetArchivesUsecase$invoke$1 msgrQuicksnapGetArchivesUsecase$invoke$1 = new MsgrQuicksnapGetArchivesUsecase$invoke$1((InterfaceC09350Kg) obj3);
        msgrQuicksnapGetArchivesUsecase$invoke$1.L$0 = obj;
        msgrQuicksnapGetArchivesUsecase$invoke$1.L$1 = obj2;
        return msgrQuicksnapGetArchivesUsecase$invoke$1.invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:8:0x003a, B:23:0x008f], limit reached: 39 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0101  */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Iterable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x008c -> B:6:0x0030). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C47765Mnp c47765Mnp;
        Set setA0x;
        List listA0t;
        List listA0t2;
        Collection collectionA0t;
        Iterator it;
        List list;
        boolean zAdd;
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(objA00);
            List list2 = (List) this.L$0;
            List list3 = (List) this.L$1;
            c47765Mnp = new C47765Mnp();
            ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayListA1R.add(((MsgrQuicksnapArchive) it2.next()).A05);
            }
            setA0x = AbstractC12100Xa.A0x(arrayListA1R);
            listA0t = AnonymousClass001.A0t();
            listA0t2 = AnonymousClass001.A0t();
            collectionA0t = AnonymousClass001.A0t();
            it = list3.iterator();
            list = list2;
            if (!it.hasNext()) {
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C1519078v c1519078v = (C1519078v) this.L$7;
            it = (Iterator) this.L$6;
            collectionA0t = (Collection) this.L$5;
            listA0t2 = (List) this.L$4;
            listA0t = (List) this.L$3;
            setA0x = (Set) this.L$2;
            c47765Mnp = (C47765Mnp) this.L$1;
            ?? r0 = (Iterable) this.L$0;
            C0AX.A01(objA00);
            List list4 = r0;
            MsgrQuicksnapCreationInfo msgrQuicksnapCreationInfo = (MsgrQuicksnapCreationInfo) objA00;
            int iOrdinal = c1519078v.A04.ordinal();
            if (iOrdinal != 1 || iOrdinal == 0) {
                MsgrQuicksnapArchive msgrQuicksnapArchive = MsgrQuicksnapArchive.A09;
                String str = msgrQuicksnapCreationInfo.A04;
                long j = c1519078v.A01;
                zAdd = listA0t.add(new MsgrQuicksnapArchive(FKT.A02, new MsgrQuicksnapMedia(msgrQuicksnapCreationInfo.A05, String.valueOf(msgrQuicksnapCreationInfo.A00), 0, 0), str, "", "", C17700kr.A00, AnonymousClass001.A0t(), j, false));
            } else {
                list = list4;
                if (iOrdinal == 2) {
                    MsgrQuicksnapArchive msgrQuicksnapArchive2 = msgrQuicksnapCreationInfo.A01;
                    list = list4;
                    if (msgrQuicksnapArchive2 != null) {
                        zAdd = listA0t2.add(msgrQuicksnapArchive2);
                    }
                }
                if (!it.hasNext()) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj2 : listA0t2) {
                        AbstractC22358AkJ.A1W(((MsgrQuicksnapArchive) obj2).A05, obj2, arrayListA0t, setA0x);
                    }
                    return C22559Ane.A00(AbstractC12100Xa.A0e(list, AbstractC12100Xa.A0e(arrayListA0t, listA0t)), 12);
                }
                c1519078v = (C1519078v) it.next();
                String str2 = c1519078v.A06;
                this.L$0 = list;
                this.L$1 = c47765Mnp;
                this.L$2 = setA0x;
                this.L$3 = listA0t;
                this.L$4 = listA0t2;
                this.L$5 = collectionA0t;
                this.L$6 = it;
                this.L$7 = c1519078v;
                this.label = 1;
                C5I4 c5i4 = c47765Mnp.A00;
                C47R c47rA02 = AbstractC53813Qbn.A02(AbstractC23840wB.A00(MsgrQuicksnapCreationInfo.class), C5I7.A00);
                C24750yX.A0K(c47rA02, AbstractC93724aA.A00(97));
                objA00 = c5i4.A00(str2, c47rA02);
                list4 = list;
                if (objA00 == c0ay) {
                    return c0ay;
                }
                MsgrQuicksnapCreationInfo msgrQuicksnapCreationInfo2 = (MsgrQuicksnapCreationInfo) objA00;
                int iOrdinal2 = c1519078v.A04.ordinal();
                if (iOrdinal2 != 1) {
                }
                MsgrQuicksnapArchive msgrQuicksnapArchive3 = MsgrQuicksnapArchive.A09;
                String str3 = msgrQuicksnapCreationInfo2.A04;
                long j2 = c1519078v.A01;
                zAdd = listA0t.add(new MsgrQuicksnapArchive(FKT.A02, new MsgrQuicksnapMedia(msgrQuicksnapCreationInfo2.A05, String.valueOf(msgrQuicksnapCreationInfo2.A00), 0, 0), str3, "", "", C17700kr.A00, AnonymousClass001.A0t(), j2, false));
            }
            Boolean boolValueOf = Boolean.valueOf(zAdd);
            list = list4;
            if (boolValueOf != null) {
                collectionA0t.add(boolValueOf);
                list = list4;
            }
            if (!it.hasNext()) {
            }
        }
    }
}
