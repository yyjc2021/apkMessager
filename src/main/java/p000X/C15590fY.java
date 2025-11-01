package p000X;

import com.facebook.common.activitythreadhook.ActivityThreadBinderHooker$ApplicationThreadBinderHook;

/* renamed from: X.0fY */
/* loaded from: classes.dex */
public final class C15590fY extends AbstractC15580fX {
    public final /* synthetic */ ActivityThreadBinderHooker$ApplicationThreadBinderHook A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C15590fY(ActivityThreadBinderHooker$ApplicationThreadBinderHook activityThreadBinderHooker$ApplicationThreadBinderHook) {
        this();
        this.A00 = activityThreadBinderHooker$ApplicationThreadBinderHook;
    }

    @Override // p000X.AbstractC15580fX
    public String A04() {
        String interfaceDescriptor = this.A00.getInterfaceDescriptor();
        return interfaceDescriptor == null ? "<No desc, likely not hooked>" : interfaceDescriptor;
    }

    public C15590fY() {
        super(true, false);
    }
}
