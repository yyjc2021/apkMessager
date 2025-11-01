package p000X;

import com.google.common.base.Function;

/* renamed from: X.63d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1284263d implements InterfaceC163327kG {
    public final /* synthetic */ Function A00;

    public C1284263d(final Function val$function) {
        this.A00 = val$function;
    }

    @Override // p000X.InterfaceC163327kG
    public Object DFl(Object key, Object value) {
        return this.A00.apply(value);
    }
}
