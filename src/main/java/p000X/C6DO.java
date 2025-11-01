package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.xapp.messaging.threadview.model.attribution.AttributionApp;
import com.facebook.xapp.messaging.threadview.model.groupedmessages.GroupedMessageForwardMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.6DO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6DO {
    public static final C6DO A00 = new C6DO();

    /* JADX WARN: Multi-variable type inference failed */
    public static final C130776Dg A00(C6DJ c6dj, InterfaceC164397m6 interfaceC164397m6, Integer num, int i, boolean z) {
        String string;
        String strB0Q = interfaceC164397m6.B0Q(c6dj, i);
        if (strB0Q == null) {
            strB0Q = "image/*";
        }
        C130776Dg c130776Dg = new C130776Dg();
        ECS ecs = (ECS) c6dj;
        c130776Dg.A00(ecs.mResultSet.getString(i, 171));
        c130776Dg.A0K = AbstractC130786Dh.A00(strB0Q);
        c130776Dg.A0F = strB0Q;
        Integer nullableInteger = ecs.mResultSet.getNullableInteger(i, 31);
        c130776Dg.A02 = (nullableInteger == null && (nullableInteger = ecs.mResultSet.getNullableInteger(i, 33)) == null) ? 0 : nullableInteger.intValue();
        Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(i, 32);
        c130776Dg.A01 = (nullableInteger2 == null && (nullableInteger2 = ecs.mResultSet.getNullableInteger(i, 34)) == null) ? 0 : nullableInteger2.intValue();
        String strB5W = interfaceC164397m6.B5W(c6dj, i);
        if (strB5W != null) {
            c130776Dg.A0G = strB5W;
            Integer nullableInteger3 = ecs.mResultSet.getNullableInteger(i, 33);
            c130776Dg.A04 = nullableInteger3 != null ? nullableInteger3.intValue() : 0;
            Integer nullableInteger4 = ecs.mResultSet.getNullableInteger(i, 34);
            c130776Dg.A03 = nullableInteger4 != null ? nullableInteger4.intValue() : 0;
            String strBJW = interfaceC164397m6.BJW(c6dj, i);
            if (strBJW != null) {
                c130776Dg.A0H = strBJW;
                c130776Dg.A0I = z;
                Long nullableLong = ecs.mResultSet.getNullableLong(i, 86);
                AttributionApp attributionApp = null;
                if (nullableLong != null) {
                    long jLongValue = nullableLong.longValue();
                    String string2 = ecs.mResultSet.getString(i, 87);
                    if (string2 != null && (string = ecs.mResultSet.getString(i, 88)) != null) {
                        String strValueOf = String.valueOf(jLongValue);
                        C2N6.A07(strValueOf, "appId");
                        attributionApp = new AttributionApp(strValueOf, string2, string);
                    }
                }
                c130776Dg.A07 = attributionApp;
                c130776Dg.A0L = C24750yX.areEqual(ecs.mResultSet.getNullableBoolean(i, 205), true);
                c130776Dg.A0B = num;
                c130776Dg.A0A = ecs.mResultSet.getNullableInteger(i, 217);
                c130776Dg.A0J = C24750yX.areEqual(ecs.mResultSet.getNullableBoolean(i, 221), true);
                c130776Dg.A00 = ecs.mResultSet.getInteger(i, 222);
                return c130776Dg;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        if (p000X.C18N.A1X(p000X.C1CO.A08(), 36323023756480256L) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C118365ha A01(C6DJ c6dj, InterfaceC164397m6 interfaceC164397m6, Boolean bool, Integer num, String str, boolean z) {
        GroupedMessageForwardMetadata groupedMessageForwardMetadata;
        if (c6dj != 0) {
            ECS ecs = (ECS) c6dj;
            if (ecs.mResultSet.getCount() != 0) {
                int iAZp = c6dj.AZp(0);
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                if (iAZp != 8) {
                    if (iAZp != 2 && iAZp != 3) {
                        return null;
                    }
                }
                C118365ha c118365ha = new C118365ha();
                C066307b c066307bA09 = AbstractC066207a.A09(0, ecs.mResultSet.getCount());
                ArrayList arrayList = new ArrayList();
                Iterator it = c066307bA09.iterator();
                while (it.hasNext()) {
                    C130776Dg c130776DgA00 = A00(c6dj, interfaceC164397m6, num, ((AbstractC09700Me) it).A00(), z);
                    if (c130776DgA00 != null) {
                        arrayList.add(new Photo(c130776DgA00));
                    }
                }
                c118365ha.A00 = AbstractC07670Bu.A00(arrayList);
                C130796Dj c130796Dj = C130796Dj.A00;
                if (!C24750yX.areEqual(bool, true) || ecs.mResultSet.getCount() <= 1) {
                    groupedMessageForwardMetadata = null;
                } else {
                    C066307b c066307bA092 = AbstractC066207a.A09(0, ecs.mResultSet.getCount());
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = c066307bA092.iterator();
                    while (it2.hasNext()) {
                        String string = ecs.mResultSet.getString(((AbstractC09700Me) it2).A00(), 1);
                        if (string != null) {
                            arrayList2.add(string);
                        }
                    }
                    ImmutableList immutableListA00 = AbstractC07670Bu.A00(arrayList2);
                    C066307b c066307bA093 = AbstractC066207a.A09(0, ecs.mResultSet.getCount());
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it3 = c066307bA093.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(Long.valueOf(ecs.mResultSet.getLong(((AbstractC09700Me) it3).A00(), 6)));
                    }
                    groupedMessageForwardMetadata = new GroupedMessageForwardMetadata(str, immutableListA00, AbstractC07670Bu.A00(arrayList3));
                }
                c118365ha.A01(c130796Dj, groupedMessageForwardMetadata);
                c118365ha.A01(C130806Dk.A00, (!C24750yX.areEqual(bool, true) || str == null || num == null) ? null : new C186378pt(str, num.intValue(), 1));
                C113925Wb c113925Wb = C113925Wb.A00;
                String string2 = ecs.mResultSet.getString(0, 77);
                c118365ha.A01(c113925Wb, string2 != null ? new C186288pk(string2, 1) : null);
                return c118365ha;
            }
        }
        return null;
    }
}
