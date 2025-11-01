package p000X;

import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2Bd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C48362Bd extends C0RQ implements Function1 {
    public C48362Bd() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ImmutableList immutableList = (ImmutableList) obj;
        if (immutableList == null) {
            throw AnonymousClass001.A0T(ECE.A00(313));
        }
        if (immutableList.isEmpty()) {
            throw new C5XN("Recipient not in contact list");
        }
        E e = immutableList.get(0);
        C24750yX.A0C(e);
        return e;
    }
}
