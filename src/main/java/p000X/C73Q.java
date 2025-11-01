package p000X;

import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.73Q, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C73Q implements InterfaceC164047lU {
    public static final C73Q A00 = new C73Q();
    public static final AnonymousClass289 A01 = C73R.A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.7jO, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0kr] */
    @Override // p000X.InterfaceC164047lU
    public /* bridge */ /* synthetic */ InterfaceC876546f A4l(ThreadMetadata threadMetadata, InterfaceC165077nI interfaceC165077nI, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities, C5W0 c5w0) {
        ?? arrayList;
        C24750yX.A0G(interfaceC162797jO, 0);
        ECS ecs = (ECS) interfaceC162797jO;
        C0MK c0mkA00 = C78V.A00(ecs.mResultSet.getString(0, 46), ecs.mResultSet.getString(0, 49));
        List list = (List) c0mkA00.first;
        List list2 = (List) c0mkA00.second;
        int iIntValue = ((Number) c0mkA00.third).intValue();
        if (iIntValue == 0) {
            arrayList = C17700kr.A00;
        } else {
            arrayList = new ArrayList();
            for (int i = 0; i < iIntValue; i++) {
                if (((CharSequence) list.get(i)).length() > 0 && ((CharSequence) list2.get(i)).length() > 0) {
                    arrayList.add(new C186438pz((String) list.get(i), (String) list2.get(i), 2));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C73R(arrayList);
    }

    @Override // p000X.InterfaceC164047lU
    public AnonymousClass289 Auy() {
        return A01;
    }
}
