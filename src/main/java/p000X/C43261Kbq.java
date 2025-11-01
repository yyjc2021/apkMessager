package p000X;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.common.monad.railway.Result;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.model.MetaAINuxArgs;
import com.meta.metaai.shared.nux.model.MetaAINuxUiConfig;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import com.meta.wearable.acdc.sdk.device.common.LinkConnectionJob;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kbq */
/* loaded from: classes8.dex */
public final class C43261Kbq implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f2490$t;
    public final Object A00;

    public C43261Kbq(Object obj, int i) {
        this.f2490$t = i;
        this.A00 = obj;
    }

    public static Result A00(Result result, Object obj, int i) {
        return result.A01(new C43345Kdp(obj, i));
    }

    public static JGU A01(Object obj) {
        return obj != null ? new C25860CHg(obj) : new C39433Iox(null);
    }

    public static InterfaceC17470kT A02(C43261Kbq c43261Kbq, Object obj) {
        C0AX.A01(obj);
        return (InterfaceC17470kT) c43261Kbq.A00;
    }

    public static void A03(TreeJNI treeJNI, AbstractCollection abstractCollection, Iterator it) {
        L4A l4a;
        C40343JAm c40343JAmA01;
        Object obj = (L4B) ((HT4) ((L4C) it.next())).A0T(ICF.class, -101031956);
        if (obj == null || (l4a = (L4A) ((HT4) obj).A0L(-933441731, ICE.class, 717394574)) == null || (c40343JAmA01 = AbstractC41139Jco.A01(l4a, treeJNI.getBooleanValue(-1970143957), treeJNI.getBooleanValue(1908135807))) == null) {
            return;
        }
        abstractCollection.add(c40343JAmA01);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x01a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ed A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(C0MK c0mk, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        BT8 bt8;
        C39705ItX c39705ItX;
        String str;
        String str2;
        UUID uuid;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        C43261Kbq c43261Kbq = this;
        if (C22712AqD.A02(48, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(c43261Kbq, interfaceC09350Kg, 48);
            }
        }
        Object objACg = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objACg);
            EnumC39758IuR enumC39758IuR = (EnumC39758IuR) c0mk.first;
            boolean zA1U = AnonymousClass001.A1U(c0mk.second);
            bt8 = (BT8) c0mk.third;
            UUID uuidRandomUUID = UUID.randomUUID();
            LinkConnectionJob linkConnectionJob = (LinkConnectionJob) c43261Kbq.A00;
            linkConnectionJob.A02 = new C43994Kop(35, uuidRandomUUID, linkConnectionJob);
            linkConnectionJob.A0F.set(new C43994Kop(36, uuidRandomUUID, linkConnectionJob));
            int iOrdinal = enumC39758IuR.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    throw C18N.A16();
                }
                C41877Jqx c41877Jqx = linkConnectionJob.A08;
                long jA0F = AbstractC36436HSr.A0F(uuidRandomUUID);
                IFF iff = linkConnectionJob.A04;
                UUID uuid2 = (UUID) iff.A02;
                int i3 = iff.A00;
                int i4 = linkConnectionJob.A03;
                Integer numA0k = AbstractC22352AkD.A0k(4001);
                String strA0e = AnonymousClass001.A0e("] Device was not allowed to connect", AbstractC36438HSt.A0y(uuidRandomUUID, "[session="));
                C24750yX.A0G(uuidRandomUUID, 1);
                C24750yX.A0G(uuid2, 3);
                C41877Jqx.A01(EnumC40071Izl.NOT_CONNECTING, c41877Jqx, numA0k, strA0e, uuid2, uuidRandomUUID, i3, i4, jA0F);
                c39705ItX = C39705ItX.A00;
                str = linkConnectionJob.A0E;
                str2 = "Device was not allowed to connect";
            } else if (zA1U) {
                C48M c48m = linkConnectionJob.A0L;
                C22712AqD.A00(c43261Kbq, bt8, uuidRandomUUID, c22712AqD, 1);
                uuid = uuidRandomUUID;
                if (c48m.Bej(c22712AqD) == c0ay) {
                    return c0ay;
                }
            } else {
                C41877Jqx c41877Jqx2 = linkConnectionJob.A08;
                long jA0F2 = AbstractC36436HSr.A0F(uuidRandomUUID);
                IFF iff2 = linkConnectionJob.A04;
                UUID uuid3 = (UUID) iff2.A02;
                int i5 = iff2.A00;
                int i6 = linkConnectionJob.A03;
                Integer numA0k2 = AbstractC22352AkD.A0k(ProcessErrorMonitorANRDetector.START_DELAY_MS);
                String strA0e2 = AnonymousClass001.A0e("] Not connecting to socket because there is no active link lease", AbstractC36438HSt.A0y(uuidRandomUUID, "[session="));
                C24750yX.A0G(uuidRandomUUID, 1);
                C24750yX.A0G(uuid3, 3);
                C41877Jqx.A01(EnumC40071Izl.NOT_CONNECTING, c41877Jqx2, numA0k2, strA0e2, uuid3, uuidRandomUUID, i5, i6, jA0F2);
                c39705ItX = C39705ItX.A00;
                str = linkConnectionJob.A0E;
                str2 = "Not connecting to socket because there is no active link lease";
            }
            c39705ItX.mo0d(str, str2);
            return C0Es.A00;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                Object obj5 = c22712AqD.A02;
                c43261Kbq = (C43261Kbq) c22712AqD.A01;
                C0AX.A01(objACg);
                obj = obj5;
                Result result = (Result) objACg;
                Object obj6 = c43261Kbq.A00;
                C43994Kop.A02(result, obj, obj6, 37);
                C43994Kop.A01(result, obj, obj6, 38);
                C43336Kdd c43336KddA00 = C43336Kdd.A00(obj6, obj, null, 31);
                c22712AqD.A01 = c43261Kbq;
                c22712AqD.A02 = obj;
                c22712AqD.A00 = 3;
                objACg = result.A03(c22712AqD, c43336KddA00);
                obj2 = obj;
                if (objACg == c0ay) {
                    return c0ay;
                }
                C43336Kdd c43336KddA002 = C43336Kdd.A00(c43261Kbq.A00, obj2, null, 32);
                c22712AqD.A01 = c43261Kbq;
                c22712AqD.A02 = obj2;
                c22712AqD.A00 = 4;
                objACg = ((Result) objACg).A03(c22712AqD, c43336KddA002);
                obj3 = obj2;
                if (objACg == c0ay) {
                }
                C43336Kdd c43336KddA003 = C43336Kdd.A00(c43261Kbq.A00, obj3, null, 33);
                c22712AqD.A01 = c43261Kbq;
                c22712AqD.A02 = obj3;
                c22712AqD.A00 = 5;
                objACg = ((Result) objACg).A03(c22712AqD, c43336KddA003);
                obj4 = obj3;
                if (objACg == c0ay) {
                }
                Result result2 = (Result) objACg;
                Object obj7 = c43261Kbq.A00;
                C43994Kop.A02(result2, obj4, obj7, 41);
                C43994Kop.A01(result2, obj4, obj7, 42);
                return C0Es.A00;
            }
            if (i2 == 3) {
                Object obj8 = c22712AqD.A02;
                c43261Kbq = (C43261Kbq) c22712AqD.A01;
                C0AX.A01(objACg);
                obj2 = obj8;
                C43336Kdd c43336KddA0022 = C43336Kdd.A00(c43261Kbq.A00, obj2, null, 32);
                c22712AqD.A01 = c43261Kbq;
                c22712AqD.A02 = obj2;
                c22712AqD.A00 = 4;
                objACg = ((Result) objACg).A03(c22712AqD, c43336KddA0022);
                obj3 = obj2;
                if (objACg == c0ay) {
                    return c0ay;
                }
                C43336Kdd c43336KddA0032 = C43336Kdd.A00(c43261Kbq.A00, obj3, null, 33);
                c22712AqD.A01 = c43261Kbq;
                c22712AqD.A02 = obj3;
                c22712AqD.A00 = 5;
                objACg = ((Result) objACg).A03(c22712AqD, c43336KddA0032);
                obj4 = obj3;
                if (objACg == c0ay) {
                }
                Result result22 = (Result) objACg;
                Object obj72 = c43261Kbq.A00;
                C43994Kop.A02(result22, obj4, obj72, 41);
                C43994Kop.A01(result22, obj4, obj72, 42);
                return C0Es.A00;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    throw AnonymousClass001.A0N();
                }
                Object obj9 = c22712AqD.A02;
                c43261Kbq = (C43261Kbq) c22712AqD.A01;
                C0AX.A01(objACg);
                obj4 = obj9;
                Result result222 = (Result) objACg;
                Object obj722 = c43261Kbq.A00;
                C43994Kop.A02(result222, obj4, obj722, 41);
                C43994Kop.A01(result222, obj4, obj722, 42);
                return C0Es.A00;
            }
            Object obj10 = c22712AqD.A02;
            c43261Kbq = (C43261Kbq) c22712AqD.A01;
            C0AX.A01(objACg);
            obj3 = obj10;
            C43336Kdd c43336KddA00322 = C43336Kdd.A00(c43261Kbq.A00, obj3, null, 33);
            c22712AqD.A01 = c43261Kbq;
            c22712AqD.A02 = obj3;
            c22712AqD.A00 = 5;
            objACg = ((Result) objACg).A03(c22712AqD, c43336KddA00322);
            obj4 = obj3;
            if (objACg == c0ay) {
                return c0ay;
            }
            Result result2222 = (Result) objACg;
            Object obj7222 = c43261Kbq.A00;
            C43994Kop.A02(result2222, obj4, obj7222, 41);
            C43994Kop.A01(result2222, obj4, obj7222, 42);
            return C0Es.A00;
        }
        UUID uuid4 = (UUID) c22712AqD.A03;
        bt8 = (BT8) c22712AqD.A02;
        c43261Kbq = (C43261Kbq) c22712AqD.A01;
        C0AX.A01(objACg);
        uuid = uuid4;
        LinkConnectionJob linkConnectionJob2 = (LinkConnectionJob) c43261Kbq.A00;
        linkConnectionJob2.A0H.invoke(new BTI(bt8, EnumC39827IvY.A02));
        C41877Jqx c41877Jqx3 = linkConnectionJob2.A08;
        long jA0F3 = AbstractC36436HSr.A0F(uuid);
        IFF iff3 = linkConnectionJob2.A04;
        UUID uuid5 = (UUID) iff3.A02;
        int i7 = iff3.A00;
        int i8 = linkConnectionJob2.A03;
        C24750yX.A0G(uuid, 1);
        C24750yX.A0G(uuid5, 3);
        UUID uuid6 = uuid;
        C41877Jqx.A02(EnumC40071Izl.CONNECTING, c41877Jqx3, uuid5, uuid6, i7, i8, jA0F3);
        linkConnectionJob2.A0B.A01(bt8, linkConnectionJob2.A0A, C0RG.A01);
        AbstractC42362K4q.A05(C39705ItX.A00, "] Building socket...", linkConnectionJob2.A0E, AbstractC36438HSt.A0y(uuid, "[session="));
        long jCurrentTimeMillis = System.currentTimeMillis();
        C24750yX.A0G(uuid5, 3);
        C41877Jqx.A02(EnumC40071Izl.CREATE_SOCKET_START, c41877Jqx3, uuid5, uuid6, i7, i8, jCurrentTimeMillis);
        InterfaceC44400Kw3 interfaceC44400Kw3 = linkConnectionJob2.A0C;
        C22712AqD.A00(c43261Kbq, uuid, null, c22712AqD, 2);
        objACg = interfaceC44400Kw3.ACg(uuid, c22712AqD);
        obj = uuid;
        if (objACg == c0ay) {
            return c0ay;
        }
        Result result3 = (Result) objACg;
        Object obj62 = c43261Kbq.A00;
        C43994Kop.A02(result3, obj, obj62, 37);
        C43994Kop.A01(result3, obj, obj62, 38);
        C43336Kdd c43336KddA004 = C43336Kdd.A00(obj62, obj, null, 31);
        c22712AqD.A01 = c43261Kbq;
        c22712AqD.A02 = obj;
        c22712AqD.A00 = 3;
        objACg = result3.A03(c22712AqD, c43336KddA004);
        obj2 = obj;
        if (objACg == c0ay) {
        }
        C43336Kdd c43336KddA00222 = C43336Kdd.A00(c43261Kbq.A00, obj2, null, 32);
        c22712AqD.A01 = c43261Kbq;
        c22712AqD.A02 = obj2;
        c22712AqD.A00 = 4;
        objACg = ((Result) objACg).A03(c22712AqD, c43336KddA00222);
        obj3 = obj2;
        if (objACg == c0ay) {
        }
        C43336Kdd c43336KddA003222 = C43336Kdd.A00(c43261Kbq.A00, obj3, null, 33);
        c22712AqD.A01 = c43261Kbq;
        c22712AqD.A02 = obj3;
        c22712AqD.A00 = 5;
        objACg = ((Result) objACg).A03(c22712AqD, c43336KddA003222);
        obj4 = obj3;
        if (objACg == c0ay) {
        }
        Result result22222 = (Result) objACg;
        Object obj72222 = c43261Kbq.A00;
        C43994Kop.A02(result22222, obj4, obj72222, 41);
        C43994Kop.A01(result22222, obj4, obj72222, 42);
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1074:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:1086:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:1098:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:1115:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:1125:0x0604 A[PHI: r3
      0x0604: PHI (r3v122 X.Isj) = (r3v177 X.Isj), (r3v178 X.Isj), (r3v179 X.Isj) binds: [B:1121:0x05f7, B:1124:0x05fd, B:1006:0x031d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1153:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:1173:0x0714  */
    /* JADX WARN: Removed duplicated region for block: B:1236:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:1280:0x09db  */
    /* JADX WARN: Removed duplicated region for block: B:1356:0x0b6c  */
    /* JADX WARN: Removed duplicated region for block: B:1395:0x0c2d  */
    /* JADX WARN: Removed duplicated region for block: B:1407:0x0c66  */
    /* JADX WARN: Removed duplicated region for block: B:1434:0x0d2a  */
    /* JADX WARN: Removed duplicated region for block: B:1464:0x0dc7  */
    /* JADX WARN: Removed duplicated region for block: B:1480:0x0e37 A[PHI: r8
      0x0e37: PHI (r8v22 java.lang.String) = (r8v19 java.lang.String), (r8v23 java.lang.String) binds: [B:1479:0x0e35, B:1477:0x0e31] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1486:0x0e66 A[PHI: r8
      0x0e66: PHI (r8v20 java.lang.String) = (r8v19 java.lang.String), (r8v22 java.lang.String) binds: [B:1479:0x0e35, B:1481:0x0e47] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1507:0x0ecc  */
    /* JADX WARN: Removed duplicated region for block: B:1523:0x0f3c A[PHI: r8
      0x0f3c: PHI (r8v16 java.lang.String) = (r8v13 java.lang.String), (r8v17 java.lang.String) binds: [B:1522:0x0f3a, B:1520:0x0f36] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1529:0x0f6b A[PHI: r8
      0x0f6b: PHI (r8v14 java.lang.String) = (r8v13 java.lang.String), (r8v16 java.lang.String) binds: [B:1522:0x0f3a, B:1524:0x0f4c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1550:0x0fd1  */
    /* JADX WARN: Removed duplicated region for block: B:1608:0x1199  */
    /* JADX WARN: Removed duplicated region for block: B:1674:0x1343 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:898:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:918:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:938:0x0197  */
    /* JADX WARN: Type inference failed for: r0v104, types: [X.KO2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v79, types: [X.KO2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v56, types: [X.KNv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.KNv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v28, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v29, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v34, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v40, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v41, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v46, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v137, types: [X.Ism, X.Jt9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v51, types: [X.Hqe, X.Isg, androidx.fragment.app.Fragment, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v32, types: [X.KOH, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v36, types: [X.KOG, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v6, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) throws Resources.NotFoundException {
        Object value;
        C42023Ju0 c42023Ju0;
        String string;
        List listA07;
        Integer num;
        String strA0k;
        String string2;
        boolean z;
        int i;
        Object obj2;
        C0AY c0ay;
        C42851KNw c42851KNw;
        Object objA00;
        Object obj3;
        ?? A0y;
        String strA0q;
        Object obj4;
        String strA0t;
        Enum enumA0h;
        C42851KNw c42851KNw2;
        InterfaceC50532OXf interfaceC50532OXf;
        Object obj5;
        Object obj6;
        ?? A0y2;
        EnumC39748IuH enumC39748IuHValueOf;
        Object obj7;
        String string3;
        KO3 ko3;
        Object obj8;
        String strA0q2;
        ?? A0y3;
        String string4;
        KO3 ko32;
        Object obj9;
        String strA0q3;
        ?? A0y4;
        String string5;
        Object obj10;
        L41 l41;
        ImagineVideoGeneration imagineVideoGenerationA00;
        Object ko33;
        View viewB19;
        Object value2;
        C41764Jn9 c41764Jn9;
        KOH koh;
        Object objA002;
        String message;
        Throwable th;
        KOJ koj;
        KOJ koj2;
        HT4 ht4;
        HT4 ht42;
        String strA0t2;
        HT4 ht4A0J;
        String strA0t3;
        HT4 ht4A0J2;
        KOJ koj3;
        HT4 ht4A0J3;
        String strA0t4;
        C0WC c0wc;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        InterfaceC44189KsX interfaceC44189KsX;
        C41715JmL c41715JmL;
        View viewA00;
        Function0 function0A00;
        Function0 function0A002;
        Function0 function0A003;
        C41969Jsg c41969JsgA09;
        Function0 function0A1N;
        Object value3;
        J9U j9u;
        Object value4;
        J9U j9u2;
        Object value5;
        String str;
        String str2;
        Object value6;
        C41755Jn0 c41755Jn0;
        C39583IrZ c39583IrZ;
        Object objA003;
        Object objA004;
        InterfaceC44194Ksc interfaceC44194Ksc;
        Context contextRequireContext;
        TaskViewModel taskViewModelA0v;
        View viewRequireView;
        Function0 function0A03;
        String str3;
        Function1 function1A00;
        C39638IsS c39638IsSA00;
        Context contextRequireContext2;
        AnonymousClass473 anonymousClass473;
        C39663Isr c39663Isr;
        EnumC39908Iwr enumC39908Iwr;
        C43982KoZ c43982KoZA00;
        C39655Isj c39655Isj;
        boolean z2;
        Integer num2;
        String string6;
        View viewA002;
        WriteWithAICreationViewModel writeWithAICreationViewModelA0K;
        String string7;
        View viewA003;
        Object objA005;
        Object objA006;
        Object objA007;
        Result resultA01;
        BTQ btq;
        switch (this.f2490$t) {
            case 0:
                if (C43306Kco.A02(9, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
                    int i2 = c43306KcoA01.A00;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA01.A00 = i2 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA01 = C43306Kco.A01(this, interfaceC09350Kg, 9);
                    }
                    obj2 = c43306KcoA01.A02;
                    c0ay = C0AY.A02;
                    int i3 = c43306KcoA01.A00;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA02 = A02(this, obj2);
                        JGU jgu = (JGU) obj;
                        if (jgu instanceof C25860CHg) {
                            Object obj16 = (L3Y) JGU.A01(jgu);
                            if (obj16 != null && (obj3 = (L3X) ((HT4) obj16).A0L(507218488, IBZ.class, -556092271)) != null) {
                                ImmutableList immutableListA0x = AbstractC165607oQ.A0x((HT4) obj3, IBY.class, 947936814, 986160359);
                                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
                                Iterator it = immutableListA0x.iterator();
                                while (it.hasNext()) {
                                    Object obj17 = (L3W) it.next();
                                    AbstractC93754aD.A1J(obj17);
                                    Object obj18 = (L3V) ((HT4) obj17).A0W(IBX.class, 1398052401, -2041839414, -550472128);
                                    String strA1J = null;
                                    if (obj18 == null || (obj4 = (L3U) ((HT4) obj18).A0L(-309210225, IBW.class, 45367990)) == null) {
                                        A0y = C17700kr.A00;
                                    } else {
                                        ImmutableList immutableListA0b = ((HT4) obj4).A0b(1419262322, IBV.class);
                                        A0y = AbstractC22356AkH.A0y(immutableListA0b);
                                        Iterator it2 = immutableListA0b.iterator();
                                        while (it2.hasNext()) {
                                            Object obj19 = (L3S) ((HT4) ((L3T) it2.next())).A0T(IBU.class, 1832400677);
                                            String strValueOf = String.valueOf(obj19 != null ? ((HT4) obj19).A0t(-798298666) : null);
                                            String strValueOf2 = String.valueOf(obj19 != null ? ((HT4) obj19).A0t(1561923207) : null);
                                            String strValueOf3 = String.valueOf(obj19 != null ? ((HT4) obj19).A0t(-979805852) : null);
                                            String strValueOf4 = String.valueOf(obj19 != null ? ((HT4) obj19).A0t(-979805852) : null);
                                            if (obj19 != null) {
                                                HT4 ht43 = (HT4) obj19;
                                                strA0t = ht43.A0t(-877823864);
                                                enumA0h = ht43.A0h(EnumC39981Iy6.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1939875509);
                                            } else {
                                                strA0t = null;
                                                enumA0h = null;
                                            }
                                            String strValueOf5 = String.valueOf(enumA0h);
                                            String strValueOf6 = String.valueOf(obj19 != null ? ((HT4) obj19).A0h(EnumC40035Iz1.A0j, -1183762788) : null);
                                            AbstractC22360AkL.A1O(strValueOf2, strValueOf3);
                                            C40341JAk c40341JAk = new C40341JAk();
                                            c40341JAk.A06 = strValueOf;
                                            c40341JAk.A07 = null;
                                            c40341JAk.A00 = strValueOf2;
                                            c40341JAk.A04 = strValueOf3;
                                            c40341JAk.A05 = strValueOf4;
                                            c40341JAk.A01 = strA0t;
                                            c40341JAk.A03 = strValueOf5;
                                            c40341JAk.A02 = strValueOf6;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            A0y.add(c40341JAk);
                                        }
                                    }
                                    EnumC39904Iwn enumC39904IwnA00 = JH8.A00(obj18 != null ? ((HT4) obj18).A0q() : null);
                                    if (obj18 == null || (strA0q = ((HT4) obj18).A0q()) == null) {
                                        strA0q = "";
                                    }
                                    EnumC39748IuH enumC39748IuH = EnumC39748IuH.A02;
                                    if (obj18 != null) {
                                        strA1J = AbstractC36435HSq.A1J(obj18);
                                    }
                                    String strValueOf7 = String.valueOf(strA1J);
                                    AbstractC93754aD.A1M(A0y, strValueOf7);
                                    C40331JAa c40331JAa = new C40331JAa();
                                    c40331JAa.A02 = enumC39904IwnA00;
                                    c40331JAa.A04 = strA0q;
                                    c40331JAa.A00 = 1;
                                    c40331JAa.A01 = enumC39748IuH;
                                    c40331JAa.A05 = A0y;
                                    c40331JAa.A03 = strValueOf7;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA1R.add(c40331JAa);
                                }
                                if (!arrayListA1R.isEmpty()) {
                                    ?? c42850KNv = new C42850KNv();
                                    c42850KNv.A00 = arrayListA1R;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c42851KNw = c42850KNv;
                                }
                                objA00 = C43306Kco.A00(c42851KNw, c43306KcoA01, interfaceC17470kTA02, 1);
                                if (objA00 == c0ay) {
                                    return c0ay;
                                }
                            }
                        } else if (!(jgu instanceof C39433Iox)) {
                            throw C18N.A16();
                        }
                        c42851KNw = C42851KNw.A00;
                        objA00 = C43306Kco.A00(c42851KNw, c43306KcoA01, interfaceC17470kTA02, 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 1:
                if (C43306Kco.A02(10, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA012 = (C43306Kco) interfaceC09350Kg;
                    int i4 = c43306KcoA012.A00;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA012.A00 = i4 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA012 = C43306Kco.A01(this, interfaceC09350Kg, 10);
                    }
                    obj2 = c43306KcoA012.A02;
                    c0ay = C0AY.A02;
                    int i5 = c43306KcoA012.A00;
                    if (i5 != 0) {
                        if (i5 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA022 = A02(this, obj2);
                        JGU jgu2 = (JGU) obj;
                        if (jgu2 instanceof C25860CHg) {
                            C25860CHg c25860CHg = (C25860CHg) jgu2;
                            if (c25860CHg != null && (interfaceC50532OXf = (InterfaceC50532OXf) c25860CHg.A00) != null && (obj5 = (InterfaceC44706L2o) interfaceC50532OXf.BAr()) != null && (obj6 = (InterfaceC44705L2n) ((HT4) obj5).A0L(1335189101, C38173IAk.class, 257629624)) != null) {
                                ImmutableList immutableListA0c = ((HT4) obj6).A0c(-1525319953, C38172IAj.class, -1518405733);
                                ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                                Iterator it3 = immutableListA0c.iterator();
                                while (it3.hasNext()) {
                                    Object obj20 = (InterfaceC44711L2t) AbstractC165607oQ.A0H((HT4) ((InterfaceC44704L2m) it3.next()), C38179IAq.class, 595798640, -1827072316);
                                    C24750yX.A0G(obj20, 0);
                                    HT4 ht44 = (HT4) obj20;
                                    Object obj21 = (InterfaceC44710L2s) ht44.A0L(-309210225, C38178IAp.class, -413951989);
                                    if (obj21 != null) {
                                        ImmutableList immutableListA0b2 = ((HT4) obj21).A0b(311201063, C38177IAo.class);
                                        A0y2 = AbstractC22356AkH.A0y(immutableListA0b2);
                                        Iterator it4 = immutableListA0b2.iterator();
                                        while (it4.hasNext()) {
                                            Object obj22 = (InterfaceC44708L2q) ((HT4) ((InterfaceC44709L2r) it4.next())).A0T(C38176IAn.class, 1207215962);
                                            if (obj22 != null && (obj7 = (InterfaceC44707L2p) AbstractC165607oQ.A0H((HT4) obj22, C38175IAm.class, -999843202, -1159895265)) != null) {
                                                HT4 ht45 = (HT4) obj7;
                                                String strA0t5 = ht45.A0t(-798298666);
                                                String strA0t6 = ht45.A0t(1979136427);
                                                String strA0t7 = ht45.A0t(1561923207);
                                                if (strA0t7 == null) {
                                                    strA0t7 = "";
                                                }
                                                String strA0t8 = ht45.A0t(-979805852);
                                                if (strA0t8 == null) {
                                                    strA0t8 = "";
                                                }
                                                String strA0t9 = ht45.A0t(1022542301);
                                                String strA0t10 = ht45.A0t(-877823864);
                                                String strA14 = AbstractC36437HSs.A14(ht45, EnumC39981Iy6.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1939875509);
                                                String strA142 = AbstractC36437HSs.A14(ht45, EnumC40035Iz1.A0j, -1183762788);
                                                C40341JAk c40341JAk2 = new C40341JAk();
                                                c40341JAk2.A06 = strA0t5;
                                                c40341JAk2.A07 = strA0t6;
                                                c40341JAk2.A00 = strA0t7;
                                                c40341JAk2.A04 = strA0t8;
                                                c40341JAk2.A05 = strA0t9;
                                                c40341JAk2.A01 = strA0t10;
                                                c40341JAk2.A03 = strA14;
                                                c40341JAk2.A02 = strA142;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                A0y2.add(c40341JAk2);
                                            }
                                        }
                                    } else {
                                        A0y2 = C17700kr.A00;
                                    }
                                    EnumC39904Iwn enumC39904IwnA002 = JH8.A00(ht44.A0m());
                                    String strA0l = ht44.A0l();
                                    if (strA0l == null) {
                                        strA0l = "";
                                    }
                                    int intValue = ht44.getIntValue(-1957892357);
                                    String strA143 = AbstractC36437HSs.A14(ht44, EnumC39993IyI.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1109722326);
                                    C24750yX.A0G(strA143, 0);
                                    try {
                                        enumC39748IuHValueOf = EnumC39748IuH.valueOf(AbstractC93754aD.A0t(strA143));
                                    } catch (IllegalArgumentException e) {
                                        C18960nH.A0Q("ImagineEditCanvasResponse", e, AbstractC10760Rg.A0Z("Invalid layout type: ", strA143));
                                        enumC39748IuHValueOf = null;
                                    }
                                    String strValueOf8 = String.valueOf(ht44.A0m());
                                    AbstractC93754aD.A1M(A0y2, strValueOf8);
                                    C40331JAa c40331JAa2 = new C40331JAa();
                                    c40331JAa2.A02 = enumC39904IwnA002;
                                    c40331JAa2.A04 = strA0l;
                                    c40331JAa2.A00 = intValue;
                                    c40331JAa2.A01 = enumC39748IuHValueOf;
                                    c40331JAa2.A05 = A0y2;
                                    c40331JAa2.A03 = strValueOf8;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0y.add(c40331JAa2);
                                }
                                if (!arrayListA0y.isEmpty()) {
                                    ?? c42850KNv2 = new C42850KNv();
                                    c42850KNv2.A00 = arrayListA0y;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c42851KNw2 = c42850KNv2;
                                }
                                objA00 = C43306Kco.A00(c42851KNw2, c43306KcoA012, interfaceC17470kTA022, 1);
                                if (objA00 == c0ay) {
                                }
                            }
                        } else if (!(jgu2 instanceof C39433Iox)) {
                            throw C18N.A16();
                        }
                        c42851KNw2 = C42851KNw.A00;
                        objA00 = C43306Kco.A00(c42851KNw2, c43306KcoA012, interfaceC17470kTA022, 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 2:
                if (C43306Kco.A02(19, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA013 = (C43306Kco) interfaceC09350Kg;
                    int i6 = c43306KcoA013.A00;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA013.A00 = i6 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA013 = C43306Kco.A01(this, interfaceC09350Kg, 19);
                    }
                    obj2 = c43306KcoA013.A02;
                    c0ay = C0AY.A02;
                    int i7 = c43306KcoA013.A00;
                    if (i7 != 0) {
                        if (i7 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA023 = A02(this, obj2);
                        JGU jgu3 = (JGU) obj;
                        if (jgu3 instanceof C25860CHg) {
                            Object obj23 = (L46) JGU.A01(jgu3);
                            if (obj23 == null || (obj8 = (L45) ((HT4) obj23).A0L(1809061109, IC9.class, 1691289357)) == null) {
                                string3 = "No section found";
                            } else {
                                ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x((HT4) obj8, IC8.class, 947936814, 996656683);
                                ArrayList arrayListA1R2 = AnonymousClass177.A1R(immutableListA0x2);
                                Iterator it5 = immutableListA0x2.iterator();
                                while (it5.hasNext()) {
                                    Object obj24 = (L44) it5.next();
                                    AbstractC93754aD.A1J(obj24);
                                    Object obj25 = (L4E) ((HT4) obj24).A0W(ICI.class, 1998391736, -1880562710, -1465591823);
                                    if (obj25 == null || (strA0q2 = ((HT4) obj25).A0q()) == null) {
                                        strA0q2 = "";
                                        if (obj25 != null) {
                                            HT4 ht46 = (HT4) obj25;
                                            Object obj26 = (L4D) ht46.A0L(-309210225, ICH.class, -1632989715);
                                            if (obj26 != null) {
                                                ImmutableList immutableListA0b3 = ((HT4) obj26).A0b(-542260764, ICG.class);
                                                A0y3 = AbstractC22356AkH.A0y(immutableListA0b3);
                                                Iterator it6 = immutableListA0b3.iterator();
                                                while (it6.hasNext()) {
                                                    A03(ht46, A0y3, it6);
                                                }
                                            } else {
                                                A0y3 = C17700kr.A00;
                                            }
                                        }
                                    }
                                    C24750yX.A0G(A0y3, 2);
                                    J9T j9t = new J9T();
                                    j9t.A00 = strA0q2;
                                    j9t.A01 = A0y3;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA1R2.add(j9t);
                                }
                                ?? ko2 = new KO2();
                                ko2.A00 = arrayListA1R2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                ko3 = ko2;
                                objA00 = C43306Kco.A00(ko3, c43306KcoA013, interfaceC17470kTA023, 1);
                                if (objA00 == c0ay) {
                                }
                            }
                        } else {
                            if (!(jgu3 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            string3 = ((C39433Iox) jgu3).A00.toString();
                        }
                        ko3 = new KO3(string3);
                        objA00 = C43306Kco.A00(ko3, c43306KcoA013, interfaceC17470kTA023, 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 3:
                if (C43306Kco.A02(20, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA014 = (C43306Kco) interfaceC09350Kg;
                    int i8 = c43306KcoA014.A00;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA014.A00 = i8 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA014 = C43306Kco.A01(this, interfaceC09350Kg, 20);
                    }
                    obj2 = c43306KcoA014.A02;
                    c0ay = C0AY.A02;
                    int i9 = c43306KcoA014.A00;
                    if (i9 != 0) {
                        if (i9 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA024 = A02(this, obj2);
                        JGU jgu4 = (JGU) obj;
                        if (jgu4 instanceof C25860CHg) {
                            Object obj27 = (L4Z) JGU.A01(jgu4);
                            if (obj27 == null || (obj9 = (L4Y) ((HT4) obj27).A0L(886166391, C38217ICc.class, -1367235824)) == null) {
                                string4 = "No section found";
                            } else {
                                ImmutableList immutableListA0x3 = AbstractC165607oQ.A0x((HT4) obj9, C38216ICb.class, 947936814, -1901427299);
                                ArrayList arrayListA1R3 = AnonymousClass177.A1R(immutableListA0x3);
                                Iterator it7 = immutableListA0x3.iterator();
                                while (it7.hasNext()) {
                                    Object obj28 = (L4X) it7.next();
                                    AbstractC93754aD.A1J(obj28);
                                    Object obj29 = (L4E) ((HT4) obj28).A0W(ICI.class, 1998391736, -1880562710, -1465591823);
                                    if (obj29 == null || (strA0q3 = ((HT4) obj29).A0q()) == null) {
                                        strA0q3 = "";
                                        if (obj29 != null) {
                                            HT4 ht47 = (HT4) obj29;
                                            Object obj30 = (L4D) ht47.A0L(-309210225, ICH.class, -1632989715);
                                            if (obj30 != null) {
                                                ImmutableList immutableListA0b4 = ((HT4) obj30).A0b(-542260764, ICG.class);
                                                A0y4 = AbstractC22356AkH.A0y(immutableListA0b4);
                                                Iterator it8 = immutableListA0b4.iterator();
                                                while (it8.hasNext()) {
                                                    A03(ht47, A0y4, it8);
                                                }
                                            } else {
                                                A0y4 = C17700kr.A00;
                                            }
                                        }
                                    }
                                    C24750yX.A0G(A0y4, 2);
                                    J9T j9t2 = new J9T();
                                    j9t2.A00 = strA0q3;
                                    j9t2.A01 = A0y4;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA1R3.add(j9t2);
                                }
                                ?? ko22 = new KO2();
                                ko22.A00 = arrayListA1R3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                ko32 = ko22;
                                objA00 = C43306Kco.A00(ko32, c43306KcoA014, interfaceC17470kTA024, 1);
                                if (objA00 == c0ay) {
                                }
                            }
                        } else {
                            if (!(jgu4 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            string4 = ((C39433Iox) jgu4).A00.toString();
                        }
                        ko32 = new KO3(string4);
                        objA00 = C43306Kco.A00(ko32, c43306KcoA014, interfaceC17470kTA024, 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 4:
                if (C43306Kco.A02(21, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA015 = (C43306Kco) interfaceC09350Kg;
                    int i10 = c43306KcoA015.A00;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA015.A00 = i10 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA015 = C43306Kco.A01(this, interfaceC09350Kg, 21);
                    }
                    obj2 = c43306KcoA015.A02;
                    c0ay = C0AY.A02;
                    int i11 = c43306KcoA015.A00;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA025 = A02(this, obj2);
                        JGU jgu5 = (JGU) obj;
                        if (jgu5 instanceof C39433Iox) {
                            Object obj31 = ((C39433Iox) jgu5).A00;
                            C18960nH.A0N("ImagineVideoRepository", "Failed to fetch video generation", obj31);
                            string5 = obj31.toString();
                        } else {
                            if (!(jgu5 instanceof C25860CHg)) {
                                throw C18N.A16();
                            }
                            Object obj32 = (L43) JGU.A01(jgu5);
                            if (obj32 == null || (obj10 = (L42) ((HT4) obj32).A0L(112202875, IC6.class, -42410940)) == null || (l41 = (L41) AbstractC165607oQ.A0H((HT4) obj10, IC5.class, -1166442541, -1518090178)) == null || (imagineVideoGenerationA00 = AbstractC41139Jco.A00(l41, null, null)) == null) {
                                string5 = "Unable to fetch video generation";
                            } else {
                                KO2 ko23 = new KO2();
                                ko23.A00 = imagineVideoGenerationA00;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                ko33 = ko23;
                                objA00 = C43306Kco.A00(ko33, c43306KcoA015, interfaceC17470kTA025, 1);
                                if (objA00 == c0ay) {
                                }
                            }
                        }
                        ko33 = new KO3(string5);
                        objA00 = C43306Kco.A00(ko33, c43306KcoA015, interfaceC17470kTA025, 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 5:
                C42034JuE c42034JuE = (C42034JuE) obj;
                C39632IsM c39632IsM = (C39632IsM) this.A00;
                C0WC c0wc2 = (C0WC) c39632IsM.A01.getValue();
                do {
                    value = c0wc2.getValue();
                    c42023Ju0 = (C42023Ju0) value;
                    string = AbstractC93744aC.A05(c39632IsM).getString(c42034JuE.A0f ? 2132026572 : 2132026542);
                    C24750yX.A0F(string);
                    if (c42034JuE.A0f) {
                        num = C0RG.A01;
                        strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A05(c39632IsM), 2132026559);
                        string2 = AbstractC93744aC.A05(c39632IsM).getString(2132026559);
                        z = !c42034JuE.A0O;
                        i = 42;
                    } else if (c42034JuE.A0V) {
                        num = C0RG.A01;
                        strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A05(c39632IsM), 2132026539);
                        string2 = AbstractC93744aC.A05(c39632IsM).getString(2132026539);
                        z = c42034JuE.A0N;
                        i = 43;
                    } else {
                        listA07 = C17700kr.A00;
                    }
                    listA07 = C24750yX.A07(new C41775JnL(null, z ? EnumC40033Iyx.A2O : EnumC40033Iyx.A1G, z ? EnumC40033Iyx.A2G : EnumC40033Iyx.A1G, EnumC40028Iys.A0P, string2, num, strA0k, C36628Had.A00(c39632IsM, i), z));
                } while (!c0wc2.AH4(value, C42023Ju0.A00(null, null, c42023Ju0, null, null, string, listA07, 16711550, 0L, false, false, false, false)));
                return C0Es.A00;
            case 6:
                if (obj instanceof C41732Jmd) {
                    C39632IsM c39632IsM2 = (C39632IsM) this.A00;
                    ImagineVideoViewModel imagineVideoViewModelA0t = AbstractC36437HSs.A0t(c39632IsM2);
                    Context context = c39632IsM2.getContext();
                    if (context != null) {
                        C43344Kdo c43344KdoA1M = AbstractC36435HSq.A1M(c39632IsM2, 21);
                        Application application = imagineVideoViewModelA0t.A0B;
                        String string8 = application.getString(2132026554);
                        String string9 = application.getString(imagineVideoViewModelA0t.A0R ? 2132026552 : 2132026550);
                        String strA0t11 = C18N.A0t(application, 2132026553);
                        DialogInterfaceOnClickListenerC42096JvP dialogInterfaceOnClickListenerC42096JvPA00 = DialogInterfaceOnClickListenerC42096JvP.A00(imagineVideoViewModelA0t, 52);
                        Integer num3 = C0RG.A00;
                        AbstractC41191Jdf.A00(context, new C40929JYj(dialogInterfaceOnClickListenerC42096JvPA00, strA0t11, num3), new C40929JYj(new DialogInterfaceOnClickListenerC42081JvA(imagineVideoViewModelA0t, c43344KdoA1M, 7), C18N.A0t(application, 2132026551), num3), string8, string9).show();
                    }
                }
                return C0Es.A00;
            case 7:
                C41626Jkh c41626Jkh = ((J91) obj).A00;
                C40846JUy c40846JUy = new C40846JUy();
                C41744Jmp c41744Jmp = (C41744Jmp) this.A00;
                InterfaceC89364Et interfaceC89364Et = c41744Jmp.A00.A00;
                if (interfaceC89364Et != null && (viewB19 = interfaceC89364Et.B19()) != null) {
                    c40846JUy.A00(viewB19.findViewWithTag(c41744Jmp.A01), viewB19, C43986Kod.A00(c41626Jkh, 16));
                }
                return C0Es.A00;
            case 8:
                if (C28997Dkn.A00(36, interfaceC09350Kg)) {
                    C28997Dkn c28997Dkn = (C28997Dkn) interfaceC09350Kg;
                    int i12 = c28997Dkn.A00;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        c28997Dkn.A00 = i12 - Integer.MIN_VALUE;
                    } else {
                        c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 36);
                    }
                    obj2 = c28997Dkn.A03;
                    c0ay = C0AY.A02;
                    int i13 = c28997Dkn.A00;
                    if (i13 != 0) {
                        if (i13 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA026 = A02(this, obj2);
                        if (obj instanceof J91) {
                            c28997Dkn.A00 = 1;
                            objA00 = interfaceC17470kTA026.emit(obj, c28997Dkn);
                            if (objA00 == c0ay) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 9:
                if (C43306Kco.A02(23, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA016 = (C43306Kco) interfaceC09350Kg;
                    int i14 = c43306KcoA016.A00;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA016.A00 = i14 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA016 = C43306Kco.A01(this, interfaceC09350Kg, 23);
                    }
                    obj2 = c43306KcoA016.A02;
                    c0ay = C0AY.A02;
                    int i15 = c43306KcoA016.A00;
                    if (i15 != 0) {
                        if (i15 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        objA00 = C43306Kco.A00(((JZY) obj).A04, c43306KcoA016, A02(this, obj2), 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 10:
                InterfaceC44185KsT interfaceC44185KsT = (InterfaceC44185KsT) obj;
                if (interfaceC44185KsT instanceof KOD) {
                    C0WC c0wc3 = ((C39574IrQ) this.A00).A05;
                    do {
                        value2 = c0wc3.getValue();
                        c41764Jn9 = (C41764Jn9) c0wc3.getValue();
                        String str4 = ((KOD) interfaceC44185KsT).A00;
                        if (str4 == null) {
                            str4 = "";
                        }
                        koh = new KOH();
                        koh.A00 = str4;
                        koh.A01 = "";
                        koh.A02 = "";
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } while (!c0wc3.AH4(value2, new C41764Jn9(koh, c41764Jn9.A03, c41764Jn9.A05, c41764Jn9.A04, c41764Jn9.A01, c41764Jn9.A00)));
                } else if (!(interfaceC44185KsT instanceof KOF)) {
                    if (!(interfaceC44185KsT instanceof KOE)) {
                        throw C18N.A16();
                    }
                    C0WC c0wc4 = ((C39574IrQ) this.A00).A05;
                    do {
                    } while (!C41900JrL.A00((C41764Jn9) c0wc4.getValue(), c0wc4.getValue(), "", c0wc4));
                }
                return C0Es.A00;
            case 11:
                if (C43306Kco.A02(24, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA017 = (C43306Kco) interfaceC09350Kg;
                    int i16 = c43306KcoA017.A00;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA017.A00 = i16 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA017 = C43306Kco.A01(this, interfaceC09350Kg, 24);
                    }
                    obj2 = c43306KcoA017.A02;
                    c0ay = C0AY.A02;
                    int i17 = c43306KcoA017.A00;
                    if (i17 != 0) {
                        if (i17 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA027 = A02(this, obj2);
                        JGU jgu6 = (JGU) obj;
                        if (jgu6 instanceof C25860CHg) {
                            objA002 = A01(JGU.A01(jgu6));
                        } else {
                            if (!(jgu6 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            objA002 = C39433Iox.A00(((C39433Iox) jgu6).A00);
                        }
                        objA00 = C43306Kco.A00(objA002, c43306KcoA017, interfaceC17470kTA027, 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 12:
                if (C43306Kco.A02(25, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA018 = (C43306Kco) interfaceC09350Kg;
                    int i18 = c43306KcoA018.A00;
                    if ((i18 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA018.A00 = i18 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA018 = C43306Kco.A01(this, interfaceC09350Kg, 25);
                    }
                    obj2 = c43306KcoA018.A02;
                    c0ay = C0AY.A02;
                    int i19 = c43306KcoA018.A00;
                    if (i19 != 0) {
                        if (i19 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA028 = A02(this, obj2);
                        JGU jgu7 = (JGU) obj;
                        String str5 = "";
                        if (jgu7 instanceof C25860CHg) {
                            HT4 ht4A0J4 = C18N.A0J((HT4) ((C25860CHg) jgu7).A00, C38099I7o.class, 316831856, -580518497);
                            if (ht4A0J4 != null && (ht4 = (HT4) AbstractC12100Xa.A0X(AbstractC22354AkF.A0q(ht4A0J4, C38098I7n.class, 1113862539))) != null && (ht42 = (HT4) ht4.A0T(C38097I7m.class, -370956560)) != null) {
                                EnumC32497FMp enumC32497FMp = (EnumC32497FMp) ht42.A0f(EnumC32497FMp.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                                C24750yX.A0K(enumC32497FMp, ECE.A00(624));
                                int iOrdinal = enumC32497FMp.ordinal();
                                if (iOrdinal == 1) {
                                    HT4 ht4A0J5 = C18N.A0J(ht42, C38096I7l.class, 830445627, 1294621117);
                                    if (ht4A0J5 == null || (ht4A0J2 = C18N.A0J(ht4A0J5, C38094I7j.class, -340323263, -934106000)) == null || (strA0t2 = ht4A0J2.A0t(951530617)) == null) {
                                        strA0t2 = "";
                                    }
                                    String strA0t12 = ht42.A0t(148586372);
                                    if (strA0t12 == null) {
                                        strA0t12 = "";
                                    }
                                    HT4 ht4A0J6 = C18N.A0J(ht42, C38096I7l.class, 830445627, 1294621117);
                                    if (ht4A0J6 != null && (ht4A0J = C18N.A0J(ht4A0J6, C38095I7k.class, 3658093, -831332178)) != null && (strA0t3 = ht4A0J.A0t(1847552473)) != null) {
                                        str5 = strA0t3;
                                    }
                                    ?? koh2 = new KOH();
                                    koh2.A00 = strA0t2;
                                    koh2.A01 = strA0t12;
                                    koh2.A02 = str5;
                                    koj3 = koh2;
                                } else if (iOrdinal == 2) {
                                    HT4 ht4A0J7 = C18N.A0J(ht42, C38096I7l.class, 830445627, 1294621117);
                                    if (ht4A0J7 != null && (ht4A0J3 = C18N.A0J(ht4A0J7, C38094I7j.class, -340323263, -934106000)) != null && (strA0t4 = ht4A0J3.A0t(951530617)) != null && strA0t4.length() != 0) {
                                        ?? kog = new KOG();
                                        kog.A00 = strA0t4;
                                        koj = kog;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        koj2 = koj;
                                        objA00 = C43306Kco.A00(koj2, c43306KcoA018, interfaceC17470kTA028, 1);
                                        if (objA00 == c0ay) {
                                        }
                                    }
                                } else if (iOrdinal == 4) {
                                    C41900JrL c41900JrL = new C41900JrL();
                                    c41900JrL.A00 = "";
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    KOJ koj4 = new KOJ();
                                    koj4.A00 = c41900JrL;
                                    koj3 = koj4;
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                koj2 = koj3;
                                objA00 = C43306Kco.A00(koj2, c43306KcoA018, interfaceC17470kTA028, 1);
                                if (objA00 == c0ay) {
                                }
                            }
                        } else {
                            if (!(jgu7 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            Object obj33 = ((C39433Iox) jgu7).A00;
                            if (C24750yX.areEqual(obj33, C39653Ish.A00)) {
                                C41900JrL c41900JrL2 = new C41900JrL();
                                c41900JrL2.A00 = "Invalid response";
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                KOJ koj5 = new KOJ();
                                koj5.A00 = c41900JrL2;
                                koj = koj5;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                koj2 = koj;
                                objA00 = C43306Kco.A00(koj2, c43306KcoA018, interfaceC17470kTA028, 1);
                                if (objA00 == c0ay) {
                                }
                            } else if (obj33 instanceof C25876CHw) {
                                C25876CHw c25876CHw = (C25876CHw) obj33;
                                if (c25876CHw == null || (th = c25876CHw.A00) == null || (message = th.getMessage()) == null) {
                                    message = "";
                                }
                                C41900JrL c41900JrL3 = new C41900JrL();
                                c41900JrL3.A00 = message;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                KOJ koj6 = new KOJ();
                                koj6.A00 = c41900JrL3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                koj2 = koj6;
                                objA00 = C43306Kco.A00(koj2, c43306KcoA018, interfaceC17470kTA028, 1);
                                if (objA00 == c0ay) {
                                }
                            } else if (obj33 != null) {
                                throw C18N.A16();
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 13:
                InterfaceC44189KsX interfaceC44189KsX2 = (InterfaceC44189KsX) obj;
                C39651Isf c39651Isf = (C39651Isf) this.A00;
                C41715JmL c41715JmL2 = (C41715JmL) c39651Isf.A03.getValue();
                KKK kkkA0D = c39651Isf.A0D();
                C41715JmL.A00(kkkA0D != null ? kkkA0D.A00() : null, c41715JmL2, interfaceC44189KsX2, null, C43744KkS.A00(c39651Isf, 6), C43744KkS.A00(c39651Isf, 7), C43744KkS.A00(c39651Isf, 8), C43647Kir.A00);
                c0wc = c39651Isf.A0J().A05;
                obj11 = C42870KOs.A00;
                c0wc.D60(obj11);
                return C0Es.A00;
            case 14:
                if (C43306Kco.A02(29, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA019 = (C43306Kco) interfaceC09350Kg;
                    int i20 = c43306KcoA019.A00;
                    if ((i20 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA019.A00 = i20 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA019 = C43306Kco.A01(this, interfaceC09350Kg, 29);
                    }
                    obj2 = c43306KcoA019.A02;
                    c0ay = C0AY.A02;
                    int i21 = c43306KcoA019.A00;
                    if (i21 != 0) {
                        if (i21 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA029 = A02(this, obj2);
                        Object objA18 = (JGU) obj;
                        Object obj34 = null;
                        if (objA18 instanceof C25860CHg) {
                            Object obj35 = (InterfaceC44750L4g) ((HT4) ((InterfaceC44751L4h) ((C25860CHg) objA18).A00)).A0L(145842664, C38226ICl.class, 1558764628);
                            objA18 = AbstractC36435HSq.A18((obj35 == null || (obj12 = (InterfaceC44749L4f) ((HT4) obj35).A0L(-340323263, C38225ICk.class, -1450558315)) == null || (obj13 = (InterfaceC44748L4e) ((HT4) obj12).A0W(C38224ICj.class, 1953093870, -1615134667, 432131710)) == null || (obj14 = (InterfaceC44747L4d) AbstractC36438HSt.A0r((HT4) obj13, C38223ICi.class, -413102376, 752222579)) == null || (obj15 = (InterfaceC44746L4c) ((HT4) obj14).A0L(3556653, C38222ICh.class, -970046018)) == null) ? null : ((HT4) obj15).A0t(-340323263));
                        } else if (!(objA18 instanceof C39433Iox)) {
                            throw C18N.A16();
                        }
                        if (objA18 instanceof C25860CHg) {
                            obj34 = ((C25860CHg) objA18).A00;
                        } else if (!(objA18 instanceof C39433Iox)) {
                            throw C18N.A16();
                        }
                        objA00 = C43306Kco.A00(obj34, c43306KcoA019, interfaceC17470kTA029, 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 15:
                interfaceC44189KsX = (InterfaceC44189KsX) obj;
                C39650Ise c39650Ise = (C39650Ise) this.A00;
                c41715JmL = (C41715JmL) c39650Ise.A02.getValue();
                KKK kkkA0D2 = c39650Ise.A0D();
                viewA00 = kkkA0D2 != null ? kkkA0D2.A00() : null;
                function0A00 = C43744KkS.A00(c39650Ise, 21);
                function0A002 = C43744KkS.A00(c39650Ise, 22);
                function0A003 = C43744KkS.A00(c39650Ise, 23);
                c41969JsgA09 = null;
                function0A1N = C43656Kj0.A00;
                C41715JmL.A00(viewA00, c41715JmL, interfaceC44189KsX, c41969JsgA09, function0A00, function0A002, function0A003, function0A1N);
                return C0Es.A00;
            case 16:
                String str6 = (String) obj;
                DeterministicThreadAIAskMetaAiViewModel deterministicThreadAIAskMetaAiViewModel = (DeterministicThreadAIAskMetaAiViewModel) this.A00;
                if (str6 != null) {
                    C0WC c0wc5 = deterministicThreadAIAskMetaAiViewModel.A05;
                    do {
                        value4 = c0wc5.getValue();
                        String str7 = deterministicThreadAIAskMetaAiViewModel.A04.A02;
                        C24750yX.A0G(str7, 1);
                        C39578IrU c39578IrU = new C39578IrU();
                        c39578IrU.A00 = str7;
                        c39578IrU.A01 = str6;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        String str8 = ((J9U) value4).A01;
                        C24750yX.A0G(str8, 0);
                        j9u2 = new J9U();
                        j9u2.A01 = str8;
                        j9u2.A00 = c39578IrU;
                    } while (!AbstractC36436HSr.A1Z(value4, j9u2, c0wc5));
                } else {
                    C0WC c0wc6 = deterministicThreadAIAskMetaAiViewModel.A05;
                    do {
                        value3 = c0wc6.getValue();
                        C39579IrV c39579IrV = new C39579IrV();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        String str9 = ((J9U) value3).A01;
                        C24750yX.A0G(str9, 0);
                        j9u = new J9U();
                        j9u.A01 = str9;
                        j9u.A00 = c39579IrV;
                    } while (!AbstractC36436HSr.A1Z(value3, j9u, c0wc6));
                }
                return C0Es.A00;
            case 17:
                C41765JnA c41765JnA = (C41765JnA) obj;
                DeterministicThreadAIViewModel deterministicThreadAIViewModel = (DeterministicThreadAIViewModel) this.A00;
                if (c41765JnA == null) {
                    C141626jv c141626jvA00 = AbstractC41826JoJ.A00(deterministicThreadAIViewModel.A02.A01);
                    c141626jvA00.A04(EnumC40018Iyh.A09, "101");
                    c141626jvA00.A04(EnumC40018Iyh.A05, C18M.A00(180));
                    c141626jvA00.A03();
                    C0WC c0wc7 = deterministicThreadAIViewModel.A05;
                    do {
                        value6 = c0wc7.getValue();
                        c41755Jn0 = (C41755Jn0) value6;
                        IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("There is no prompts");
                        c39583IrZ = new C39583IrZ();
                        c39583IrZ.A00 = illegalStateExceptionA0P;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } while (!c0wc7.AH4(value6, C41755Jn0.A00(c39583IrZ, c41755Jn0.A01, c41755Jn0.A02, c41755Jn0.A03)));
                } else {
                    C0WC c0wc8 = deterministicThreadAIViewModel.A05;
                    if (((C41755Jn0) c0wc8.getValue()).A00 instanceof C39584Ira) {
                        J9X j9x = c41765JnA.A00;
                        int length = -1;
                        int length2 = (j9x == null || (str2 = j9x.A00) == null) ? -1 : str2.length();
                        J18 j18 = ((C41755Jn0) c0wc8.getValue()).A00;
                        C24750yX.A0K(j18, "null cannot be cast to non-null type com.meta.metaai.promptsheet.creation.impl.viewmodel.ThreadTaskPromptUIState.Data");
                        J9X j9x2 = ((C39584Ira) j18).A00.A00;
                        if (j9x2 != null && (str = j9x2.A00) != null) {
                            length = str.length();
                        }
                        if (length2 >= length) {
                            J9X j9x3 = null;
                            if (j9x != null) {
                                String str10 = j9x.A00;
                                C24750yX.A0G(str10, 0);
                                j9x3 = new J9X();
                                j9x3.A00 = str10;
                                j9x3.A01 = true;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            c41765JnA = new C41765JnA(j9x3, c41765JnA.A01, c41765JnA.A02, c41765JnA.A04, c41765JnA.A03, c41765JnA.A05);
                        }
                    }
                    do {
                        value5 = c0wc8.getValue();
                    } while (!c0wc8.AH4(value5, C41755Jn0.A00(new C39584Ira(c41765JnA), c41765JnA.A01, c41765JnA.A02, ((C41755Jn0) value5).A03)));
                }
                return C0Es.A00;
            case 18:
                if (C43306Kco.A02(34, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA0110 = (C43306Kco) interfaceC09350Kg;
                    int i22 = c43306KcoA0110.A00;
                    if ((i22 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA0110.A00 = i22 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA0110 = C43306Kco.A01(this, interfaceC09350Kg, 34);
                    }
                    obj2 = c43306KcoA0110.A02;
                    c0ay = C0AY.A02;
                    int i23 = c43306KcoA0110.A00;
                    if (i23 != 0) {
                        if (i23 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA0210 = A02(this, obj2);
                        JGU jgu8 = (JGU) obj;
                        if (jgu8 instanceof C25860CHg) {
                            objA003 = A01(JGU.A01(jgu8));
                        } else {
                            if (!(jgu8 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            objA003 = C39433Iox.A00(((C39433Iox) jgu8).A00);
                        }
                        objA00 = C43306Kco.A00(objA003, c43306KcoA0110, interfaceC17470kTA0210, 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 19:
                if (C43306Kco.A02(35, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA0111 = (C43306Kco) interfaceC09350Kg;
                    int i24 = c43306KcoA0111.A00;
                    if ((i24 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA0111.A00 = i24 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA0111 = C43306Kco.A01(this, interfaceC09350Kg, 35);
                    }
                    obj2 = c43306KcoA0111.A02;
                    c0ay = C0AY.A02;
                    int i25 = c43306KcoA0111.A00;
                    if (i25 != 0) {
                        if (i25 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA0211 = A02(this, obj2);
                        JGU jgu9 = (JGU) obj;
                        if (jgu9 instanceof C25860CHg) {
                            objA004 = A01(JGU.A01(jgu9));
                        } else {
                            if (!(jgu9 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            objA004 = C39433Iox.A00(((C39433Iox) jgu9).A00);
                        }
                        objA00 = C43306Kco.A00(objA004, c43306KcoA0111, interfaceC17470kTA0211, 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 20:
                J1A j1a = (J1A) obj;
                if (j1a instanceof C39591Irh) {
                    Fragment fragment = (Fragment) this.A00;
                    C39591Irh c39591Irh = (C39591Irh) j1a;
                    String str11 = c39591Irh.A01;
                    MetaAIPsiConversationModel metaAIPsiConversationModel = c39591Irh.A00;
                    boolean zA0Q = C24750yX.A0Q(0, str11, metaAIPsiConversationModel);
                    Bundle bundle = new Bundle(0);
                    bundle.putString("USER_PROMPT_KEY", str11);
                    bundle.putParcelable("CONVERSATION_MODEL_KEY", new OpaqueParcelable(metaAIPsiConversationModel));
                    bundle.putBoolean("IS_SINGLE_FRAGMENT", false);
                    C0A7 c0a7A0H = AbstractC22360AkL.A0H(fragment);
                    c0a7A0H.A0G(bundle, C39630IsK.class, R.id._name_removed__res_0x7f0b0e4b);
                    AbstractC36438HSt.A1F(c0a7A0H, C39630IsK.class, zA0Q);
                } else if (j1a instanceof C39593Irj) {
                    AbstractC39424Ioo abstractC39424Ioo = (AbstractC39424Ioo) this.A00;
                    abstractC39424Ioo.A0H(new C43369KeH(C18N.A0t(abstractC39424Ioo.requireContext(), 2132031159), abstractC39424Ioo, 5));
                } else if (!(j1a instanceof C39592Iri)) {
                    throw C18N.A16();
                }
                C37462Hr8.A00(C39592Iri.A00, (C37462Hr8) ((C39636IsQ) this.A00).A00.getValue());
                return C0Es.A00;
            case 21:
                Fragment fragment2 = (Fragment) this.A00;
                J1D j1d = ((C41903JrO) obj).A00;
                if ((j1d instanceof C39674It2) || (j1d instanceof C39677It5)) {
                    c39638IsSA00 = JHW.A00(fragment2);
                    c39638IsSA00.A0H(null);
                }
                return C0Es.A00;
            case 22:
                C39655Isj c39655Isj2 = (C39655Isj) this.A00;
                J1D j1d2 = ((C41903JrO) obj).A00;
                c39655Isj = c39655Isj2;
                if (j1d2 instanceof C39674It2) {
                    c39655Isj.A0A();
                } else if (j1d2 instanceof C39677It5) {
                    c39655Isj2.A05.invoke(EnumC39784Iur.A03);
                    c39655Isj = c39655Isj2;
                    c39655Isj.A0A();
                }
                return C0Es.A00;
            case 23:
                interfaceC44194Ksc = (InterfaceC44194Ksc) obj;
                C39423Ion c39423Ion = (C39423Ion) this.A00;
                contextRequireContext = c39423Ion.requireContext();
                taskViewModelA0v = AbstractC36437HSs.A0v(c39423Ion);
                viewRequireView = c39423Ion.requireView();
                function0A03 = C43765Kkn.A03(c39423Ion, 49);
                str3 = "TaskLauncher";
                function1A00 = C43957KoA.A00;
                AbstractC40564JJf.A00(contextRequireContext, viewRequireView, taskViewModelA0v, interfaceC44194Ksc, str3, function0A03, function1A00);
                return C0Es.A00;
            case 24:
                interfaceC44194Ksc = (InterfaceC44194Ksc) obj;
                C39425Iop c39425Iop = (C39425Iop) this.A00;
                contextRequireContext = c39425Iop.requireContext();
                taskViewModelA0v = (TaskViewModel) c39425Iop.A01.getValue();
                viewRequireView = c39425Iop.requireView();
                function1A00 = C43982KoZ.A00(c39425Iop, 8);
                str3 = "TaskManagementLauncher";
                function0A03 = C43702Kjk.A00;
                AbstractC40564JJf.A00(contextRequireContext, viewRequireView, taskViewModelA0v, interfaceC44194Ksc, str3, function0A03, function1A00);
                return C0Es.A00;
            case 25:
                if (C43306Kco.A02(40, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA0112 = (C43306Kco) interfaceC09350Kg;
                    int i26 = c43306KcoA0112.A00;
                    if ((i26 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA0112.A00 = i26 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA0112 = C43306Kco.A01(this, interfaceC09350Kg, 40);
                    }
                    obj2 = c43306KcoA0112.A02;
                    c0ay = C0AY.A02;
                    int i27 = c43306KcoA0112.A00;
                    if (i27 != 0) {
                        if (i27 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        objA00 = C43306Kco.A00(((C22606AoP) obj).A08, c43306KcoA0112, A02(this, obj2), 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 26:
                C25859CHf c25859CHf = (C25859CHf) this.A00;
                if (obj != CK0.A04 && obj != CK0.A05) {
                    AbstractC22355AkG.A0l(c25859CHf).A06();
                }
                return C0Es.A00;
            case 27:
                if (C43306Kco.A02(41, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA0113 = (C43306Kco) interfaceC09350Kg;
                    int i28 = c43306KcoA0113.A00;
                    if ((i28 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA0113.A00 = i28 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA0113 = C43306Kco.A01(this, interfaceC09350Kg, 41);
                    }
                    obj2 = c43306KcoA0113.A02;
                    c0ay = C0AY.A02;
                    int i29 = c43306KcoA0113.A00;
                    if (i29 != 0) {
                        if (i29 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        objA00 = C43306Kco.A00(((C22606AoP) obj).A0B, c43306KcoA0113, A02(this, obj2), 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 28:
                if (C43306Kco.A02(42, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA0114 = (C43306Kco) interfaceC09350Kg;
                    int i30 = c43306KcoA0114.A00;
                    if ((i30 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA0114.A00 = i30 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA0114 = C43306Kco.A01(this, interfaceC09350Kg, 42);
                    }
                    obj2 = c43306KcoA0114.A02;
                    c0ay = C0AY.A02;
                    int i31 = c43306KcoA0114.A00;
                    if (i31 != 0) {
                        if (i31 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        objA00 = C43306Kco.A00(Boolean.valueOf(((C22606AoP) obj).A0U), c43306KcoA0114, A02(this, obj2), 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 29:
                if (C43306Kco.A02(43, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA0115 = (C43306Kco) interfaceC09350Kg;
                    int i32 = c43306KcoA0115.A00;
                    if ((i32 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA0115.A00 = i32 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA0115 = C43306Kco.A01(this, interfaceC09350Kg, 43);
                    }
                    obj2 = c43306KcoA0115.A02;
                    c0ay = C0AY.A02;
                    int i33 = c43306KcoA0115.A00;
                    if (i33 != 0) {
                        if (i33 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        objA00 = C43306Kco.A00(Boolean.valueOf(((C22606AoP) obj).A0Q), c43306KcoA0115, A02(this, obj2), 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 30:
                C41903JrO c41903JrO = (C41903JrO) obj;
                C23152Ay4 c23152Ay4 = (C23152Ay4) this.A00;
                J1D j1d3 = c41903JrO.A00;
                Boolean bool = c41903JrO.A01;
                if (j1d3 instanceof C39674It2) {
                    if (bool == null || bool.booleanValue()) {
                        C23152Ay4.A01(c23152Ay4);
                        c23152Ay4.A07.D60(CKS.A07);
                    } else {
                        C23152Ay4.A00(c23152Ay4);
                    }
                    c23152Ay4.A03.A02(c23152Ay4.A01, true);
                } else if (j1d3 instanceof C39677It5) {
                    c23152Ay4.A07.D60(CKS.A06);
                    c23152Ay4.A03.A02(c23152Ay4.A01, false);
                    C23152Ay4.A00(c23152Ay4);
                }
                return C0Es.A00;
            case 31:
                ?? r4 = (C39652Isg) this.A00;
                J1D j1d4 = ((C41903JrO) obj).A00;
                if (!(j1d4 instanceof C39675It3)) {
                    if (j1d4 instanceof C39674It2) {
                        C39652Isg.A03(r4);
                    } else {
                        c39638IsSA00 = r4;
                        if (j1d4 instanceof C39677It5) {
                            c39638IsSA00.A0H(null);
                        }
                    }
                    return C0Es.A00;
                }
                contextRequireContext2 = r4.requireContext();
                anonymousClass473 = ((C42775KKw) r4.A07()).A00.A00;
                c39663Isr = ((C42775KKw) r4.A07()).A00;
                C40971Ja0 c40971Ja0 = r4.A0K().A06;
                enumC39908Iwr = c40971Ja0.A0G ? EnumC39908Iwr.A0D : c40971Ja0.A0F ? EnumC39908Iwr.A0C : EnumC39908Iwr.A0B;
                c43982KoZA00 = C43982KoZ.A00(r4, 33);
                boolean zA1Z = AbstractC22357AkI.A1Z(c39663Isr);
                C40971Ja0 c40971Ja02 = c39663Isr.A01;
                C41751Jmw c41751Jmw = c40971Ja02.A04;
                C42031JuB c42031JuB = C42031JuB.A00;
                C42031JuB.A04(anonymousClass473);
                z2 = false;
                MetaAINuxUiConfig metaAINuxUiConfig = new MetaAINuxUiConfig(null, false, zA1Z, false, zA1Z);
                boolean z3 = c40971Ja02.A0G;
                boolean z4 = c40971Ja02.A0F;
                num2 = c40971Ja02.A05;
                String strA01 = AbstractC41152Jd1.A01(num2);
                boolean zA0O = AbstractC33121bL.A0O();
                Integer num4 = c41751Jmw.A00;
                if ((num2 != C0RG.A02 || num2 == C0RG.A15 || num2 == C0RG.A1O || num2 == C0RG.A07 || num2 == C0RG.A08 || num2 == C0RG.A0B || num2 == C0RG.A00 || num2 == C0RG.A01) && c42031JuB.A09(anonymousClass473) && C42031JuB.A04(anonymousClass473)) {
                    z2 = true;
                }
                MetaAILoggingParams metaAILoggingParams = c40971Ja02.A01;
                AbstractC41149Jcy.A01(contextRequireContext2, c39663Isr.A00, new MetaAINuxArgs(new MetaAILoggingParams(EnumC40066Izg.MISC, metaAILoggingParams.A01, metaAILoggingParams.A04, metaAILoggingParams.A09, metaAILoggingParams.A02, metaAILoggingParams.A07, null, null, null, null, null), enumC39908Iwr, metaAINuxUiConfig, num4, strA01, null, z3, z4, zA0O, z2, false), C43982KoZ.A00(c43982KoZA00, 42));
                return C0Es.A00;
            case 32:
                AbstractC39424Ioo abstractC39424Ioo2 = (AbstractC39424Ioo) this.A00;
                abstractC39424Ioo2.A0G(C42023Ju0.A00(null, abstractC39424Ioo2.A0E(), (C42023Ju0) obj, null, null, null, null, 16773119, 0L, false, false, false, false));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                InterfaceC44197Ksf interfaceC44197Ksf = (InterfaceC44197Ksf) obj;
                C39652Isg c39652Isg = (C39652Isg) this.A00;
                if (interfaceC44197Ksf instanceof KPX) {
                    c39652Isg.A0H(null);
                    c39652Isg.A0K().A0D(AbstractC36435HSq.A1N(c39652Isg, 39), C43982KoZ.A00(c39652Isg, 34));
                } else if (interfaceC44197Ksf instanceof KPW) {
                    C41746Jmr c41746Jmr = ((KPW) interfaceC44197Ksf).A00;
                    String strA0t13 = c41746Jmr.A00;
                    boolean z5 = c41746Jmr.A01;
                    if (strA0t13 == null) {
                        strA0t13 = C18N.A0t(c39652Isg.requireContext(), 2132026846);
                    }
                    EnumC39807IvE enumC39807IvE = EnumC39807IvE.A02;
                    C29101DnA c29101DnAA1N = null;
                    if (z5) {
                        string6 = c39652Isg.requireContext().getString(2132026847);
                        c29101DnAA1N = AbstractC36435HSq.A1N(c39652Isg, 44);
                    } else {
                        string6 = null;
                    }
                    KKK kkkA0D3 = c39652Isg.A0D();
                    if (kkkA0D3 != null && (viewA002 = kkkA0D3.A00()) != null) {
                        new C40846JUy().A00(null, viewA002, new HKA(enumC39807IvE, c29101DnAA1N, string6, strA0t13, 6));
                    }
                }
                writeWithAICreationViewModelA0K = c39652Isg.A0K();
                c0wc = writeWithAICreationViewModelA0K.A08;
                obj11 = KPY.A00;
                c0wc.D60(obj11);
                return C0Es.A00;
            case 34:
                interfaceC44189KsX = (InterfaceC44189KsX) obj;
                C39652Isg c39652Isg2 = (C39652Isg) this.A00;
                c41715JmL = (C41715JmL) c39652Isg2.A07.getValue();
                KKK kkkA0D4 = c39652Isg2.A0D();
                viewA00 = kkkA0D4 != null ? kkkA0D4.A00() : null;
                function0A00 = AbstractC36435HSq.A1N(c39652Isg2, 40);
                function0A002 = AbstractC36435HSq.A1N(c39652Isg2, 41);
                function0A003 = AbstractC36435HSq.A1N(c39652Isg2, 42);
                function0A1N = AbstractC36435HSq.A1N(c39652Isg2, 43);
                c41969JsgA09 = null;
                C41715JmL.A00(viewA00, c41715JmL, interfaceC44189KsX, c41969JsgA09, function0A00, function0A002, function0A003, function0A1N);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C39658Ism c39658Ism = (C39658Ism) this.A00;
                c39658Ism.A0C(C42023Ju0.A00(null, c39658Ism.A00, (C42023Ju0) obj, null, null, null, null, 16773119, 0L, false, false, false, false));
                return C0Es.A00;
            case 36:
                ?? r3 = (C39658Ism) this.A00;
                J1D j1d5 = ((C41903JrO) obj).A00;
                if (!(j1d5 instanceof C39675It3)) {
                    if (j1d5 instanceof C39674It2) {
                        if (C41969Jsg.A02(r3)) {
                            r3.A0D(C43968KoL.A00);
                        }
                        C39658Ism.A04(r3);
                    } else {
                        c39655Isj = r3;
                        if (j1d5 instanceof C39677It5) {
                        }
                    }
                    return C0Es.A00;
                }
                contextRequireContext2 = r3.A00;
                anonymousClass473 = r3.A01;
                c39663Isr = r3.A07;
                C40971Ja0 c40971Ja03 = c39663Isr.A01;
                enumC39908Iwr = c40971Ja03.A0G ? EnumC39908Iwr.A0D : c40971Ja03.A0F ? EnumC39908Iwr.A0C : EnumC39908Iwr.A0B;
                c43982KoZA00 = C43982KoZ.A00(r3, 36);
                boolean zA1Z2 = AbstractC22357AkI.A1Z(c39663Isr);
                C40971Ja0 c40971Ja022 = c39663Isr.A01;
                C41751Jmw c41751Jmw2 = c40971Ja022.A04;
                C42031JuB c42031JuB2 = C42031JuB.A00;
                C42031JuB.A04(anonymousClass473);
                z2 = false;
                MetaAINuxUiConfig metaAINuxUiConfig2 = new MetaAINuxUiConfig(null, false, zA1Z2, false, zA1Z2);
                boolean z32 = c40971Ja022.A0G;
                boolean z42 = c40971Ja022.A0F;
                num2 = c40971Ja022.A05;
                String strA012 = AbstractC41152Jd1.A01(num2);
                boolean zA0O2 = AbstractC33121bL.A0O();
                Integer num42 = c41751Jmw2.A00;
                if (num2 != C0RG.A02) {
                    z2 = true;
                    MetaAILoggingParams metaAILoggingParams2 = c40971Ja022.A01;
                    AbstractC41149Jcy.A01(contextRequireContext2, c39663Isr.A00, new MetaAINuxArgs(new MetaAILoggingParams(EnumC40066Izg.MISC, metaAILoggingParams2.A01, metaAILoggingParams2.A04, metaAILoggingParams2.A09, metaAILoggingParams2.A02, metaAILoggingParams2.A07, null, null, null, null, null), enumC39908Iwr, metaAINuxUiConfig2, num42, strA012, null, z32, z42, zA0O2, z2, false), C43982KoZ.A00(c43982KoZA00, 42));
                    break;
                } else {
                    z2 = true;
                    MetaAILoggingParams metaAILoggingParams22 = c40971Ja022.A01;
                    AbstractC41149Jcy.A01(contextRequireContext2, c39663Isr.A00, new MetaAINuxArgs(new MetaAILoggingParams(EnumC40066Izg.MISC, metaAILoggingParams22.A01, metaAILoggingParams22.A04, metaAILoggingParams22.A09, metaAILoggingParams22.A02, metaAILoggingParams22.A07, null, null, null, null, null), enumC39908Iwr, metaAINuxUiConfig2, num42, strA012, null, z32, z42, zA0O2, z2, false), C43982KoZ.A00(c43982KoZA00, 42));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                InterfaceC44197Ksf interfaceC44197Ksf2 = (InterfaceC44197Ksf) obj;
                C39658Ism c39658Ism2 = (C39658Ism) this.A00;
                if (interfaceC44197Ksf2 instanceof KPX) {
                    c39658Ism2.A0A();
                } else if (interfaceC44197Ksf2 instanceof KPW) {
                    C41746Jmr c41746Jmr2 = ((KPW) interfaceC44197Ksf2).A00;
                    String strA0t14 = c41746Jmr2.A00;
                    boolean z6 = c41746Jmr2.A01;
                    if (strA0t14 == null) {
                        strA0t14 = C18N.A0t(((AbstractC41978Jt9) c39658Ism2).A00, 2132026846);
                    }
                    EnumC39807IvE enumC39807IvE2 = EnumC39807IvE.A02;
                    HZH hzh = null;
                    if (z6) {
                        string7 = ((AbstractC41978Jt9) c39658Ism2).A00.getString(2132026847);
                        hzh = new HZH(c39658Ism2, 5);
                    } else {
                        string7 = null;
                    }
                    if (C41969Jsg.A03(c39658Ism2) && (viewA003 = C41969Jsg.A01(c39658Ism2.A09()).A00.A00()) != null) {
                        new C40846JUy().A00(null, viewA003, new HKA(enumC39807IvE2, hzh, string7, strA0t14, 7));
                    }
                }
                writeWithAICreationViewModelA0K = c39658Ism2.A06;
                if (writeWithAICreationViewModelA0K == null) {
                    AbstractC22352AkD.A14();
                    throw C0RU.createAndThrow();
                }
                c0wc = writeWithAICreationViewModelA0K.A08;
                obj11 = KPY.A00;
                c0wc.D60(obj11);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                interfaceC44189KsX = (InterfaceC44189KsX) obj;
                C39658Ism c39658Ism3 = (C39658Ism) this.A00;
                c41715JmL = (C41715JmL) c39658Ism3.A08.getValue();
                c41969JsgA09 = c39658Ism3.A09();
                function0A00 = AbstractC36435HSq.A1N(c39658Ism3, 48);
                function0A002 = AbstractC36435HSq.A1N(c39658Ism3, 49);
                viewA00 = null;
                function0A003 = new HZH(c39658Ism3, 0);
                function0A1N = new HZH(c39658Ism3, 1);
                C41715JmL.A00(viewA00, c41715JmL, interfaceC44189KsX, c41969JsgA09, function0A00, function0A002, function0A003, function0A1N);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                if (C43306Kco.A02(47, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA0116 = (C43306Kco) interfaceC09350Kg;
                    int i34 = c43306KcoA0116.A00;
                    if ((i34 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA0116.A00 = i34 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA0116 = C43306Kco.A01(this, interfaceC09350Kg, 47);
                    }
                    obj2 = c43306KcoA0116.A02;
                    c0ay = C0AY.A02;
                    int i35 = c43306KcoA0116.A00;
                    if (i35 != 0) {
                        if (i35 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA0212 = A02(this, obj2);
                        JGU jgu10 = (JGU) obj;
                        if (jgu10 instanceof C25860CHg) {
                            objA005 = A01(JGU.A01(jgu10));
                        } else {
                            if (!(jgu10 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            objA005 = C39433Iox.A00(((C39433Iox) jgu10).A00);
                        }
                        objA00 = C43306Kco.A00(objA005, c43306KcoA0116, interfaceC17470kTA0212, 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (C43306Kco.A02(48, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA0117 = (C43306Kco) interfaceC09350Kg;
                    int i36 = c43306KcoA0117.A00;
                    if ((i36 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA0117.A00 = i36 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA0117 = C43306Kco.A01(this, interfaceC09350Kg, 48);
                    }
                    obj2 = c43306KcoA0117.A02;
                    c0ay = C0AY.A02;
                    int i37 = c43306KcoA0117.A00;
                    if (i37 != 0) {
                        if (i37 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA0213 = A02(this, obj2);
                        JGU jgu11 = (JGU) obj;
                        if (jgu11 instanceof C25860CHg) {
                            objA006 = A01(JGU.A01(jgu11));
                        } else {
                            if (!(jgu11 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            objA006 = C39433Iox.A00(((C39433Iox) jgu11).A00);
                        }
                        objA00 = C43306Kco.A00(objA006, c43306KcoA0117, interfaceC17470kTA0213, 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                if (C43306Kco.A02(49, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA0118 = (C43306Kco) interfaceC09350Kg;
                    int i38 = c43306KcoA0118.A00;
                    if ((i38 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA0118.A00 = i38 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA0118 = C43306Kco.A01(this, interfaceC09350Kg, 49);
                    }
                    obj2 = c43306KcoA0118.A02;
                    c0ay = C0AY.A02;
                    int i39 = c43306KcoA0118.A00;
                    if (i39 != 0) {
                        if (i39 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA0214 = A02(this, obj2);
                        JGU jgu12 = (JGU) obj;
                        if (jgu12 instanceof C25860CHg) {
                            objA007 = A01(JGU.A01(jgu12));
                        } else {
                            if (!(jgu12 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            objA007 = C39433Iox.A00(((C39433Iox) jgu12).A00);
                        }
                        objA00 = C43306Kco.A00(objA007, c43306KcoA0118, interfaceC17470kTA0214, 1);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C38282IEr c38282IEr = (C38282IEr) obj;
                C39705ItX c39705ItX = C39705ItX.A00;
                C42893KPs c42893KPs = (C42893KPs) this.A00;
                String str12 = c42893KPs.A08;
                AbstractC42362K4q.A03(c39705ItX, c38282IEr, "Link Switch Event: ", str12, AnonymousClass001.A0k());
                BTQ btq2 = c38282IEr.A00;
                if (btq2 != null && (btq = c38282IEr.A02) != null && AbstractC36435HSq.A1G(btq2) == EnumC52261PjT.MAIN && AbstractC36435HSq.A1G(btq) == EnumC52261PjT.READY && c38282IEr.A0B) {
                    C42893KPs.A00(btq2, btq, EnumC39827IvY.A05, EnumC39827IvY.A04, c42893KPs, c42893KPs.A0E, c42893KPs.A0G, c42893KPs.A0J, c42893KPs.A0S, c42893KPs.A0Y);
                    resultA01 = AbstractC42006Jte.A02(C0Es.A00);
                } else {
                    resultA01 = AbstractC42006Jte.A01(c38282IEr);
                }
                A00(A00(A00(A00(A00(A00(A00(A00(A00(A00(A00(A00(A00(A00(A00(resultA01, c42893KPs, 63), c42893KPs, 64), c42893KPs, 65), c42893KPs, 66), c42893KPs, 67), c42893KPs, 68), c42893KPs, 69), c42893KPs, 70), c42893KPs, 71), c42893KPs, 56), c42893KPs, 57), c42893KPs, 58), c42893KPs, 59), c42893KPs, 60), c42893KPs, 61).A01(AbstractC36435HSq.A1L(c42893KPs, 62));
                c39705ItX.mo0d(str12, "Link Switch Event Complete");
                return C0Es.A00;
            default:
                return A04((C0MK) obj, interfaceC09350Kg);
        }
    }
}
