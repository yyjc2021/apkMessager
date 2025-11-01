package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.SingletonImmutableSet;

/* renamed from: X.3x3 */
/* loaded from: classes3.dex */
public final class C84873x3 implements InterfaceC89814Gv {
    public static final ImmutableSet A00 = new SingletonImmutableSet("use_native_entrypoint_for_stars_on_reels");

    @Override // p000X.InterfaceC89814Gv
    public ImmutableSet B4L() {
        return A00;
    }

    @Override // p000X.InterfaceC89814Gv
    public Object B4M(String str) {
        if (str.equals("use_native_entrypoint_for_stars_on_reels")) {
            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339713260063279L));
        }
        throw AbstractC10760Rg.A04("Unknown param name: ", str);
    }
}
