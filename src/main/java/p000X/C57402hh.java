package p000X;

import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2hh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57402hh extends C0RQ implements Function1 {
    public static final C57402hh A00 = new C57402hh();

    public C57402hh() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ImmutableList immutableList = (ImmutableList) obj;
        if (immutableList != null) {
            return new C56432fa(immutableList);
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }
}
