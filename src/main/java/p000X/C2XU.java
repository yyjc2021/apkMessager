package p000X;

import java.util.Map;

/* renamed from: X.2XU */
/* loaded from: classes2.dex */
public final class C2XU extends C4ED {
    @Override // p000X.C4ED
    public String A00() {
        return "messenger_only_has_no_password";
    }

    @Override // p000X.C4ED
    public boolean A01(Boolean bool, Long l, String str, Map map) {
        return bool != null && C24750yX.areEqual(Boolean.valueOf(C18P.A0Y().A2I ^ true), bool);
    }
}
