package p000X;

import java.util.Map;

/* renamed from: X.4Iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC90204Iv implements C4Ln {
    public Map A00;

    @Override // p000X.C4Ln
    public C1GB AfI() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C4Ln
    public AbstractC77993jo AfQ() {
        return null;
    }

    @Override // p000X.C4Ln
    public Object AiD(String str) {
        Map map = this.A00;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    @Override // p000X.C4Ln
    public String Aww() {
        return null;
    }

    @Override // p000X.C4Ln
    public float B4T() {
        Map map = this.A00;
        if (map == null || !map.containsKey("parent_height_percent")) {
            return -1.0f;
        }
        Object obj = map.get("parent_height_percent");
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Float");
        return ((Number) obj).floatValue();
    }

    @Override // p000X.C4Ln
    public float B4Y() {
        Map map = this.A00;
        if (map == null || !map.containsKey("parent_width_percent")) {
            return -1.0f;
        }
        Object obj = map.get("parent_width_percent");
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Float");
        return ((Number) obj).floatValue();
    }

    @Override // p000X.C4Ln
    public C89744Gn B9Z() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C4Ln
    public int BF3() {
        Map map = this.A00;
        if (map == null || !map.containsKey("span_size")) {
            return 1;
        }
        Object obj = map.get("span_size");
        if (obj != null) {
            return ((Number) obj).intValue();
        }
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Int");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4Ln
    public C3CP BNv() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C4Ln
    public InterfaceC51822Ri BNw() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C4Ln
    public int BO2() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C4Ln
    public boolean BRI() {
        return false;
    }

    @Override // p000X.C4Ln
    public boolean BXt() {
        Map map = this.A00;
        if (map == null || !map.containsKey("is_full_span")) {
            return false;
        }
        Object obj = map.get("is_full_span");
        if (obj != null) {
            return ((Boolean) obj).booleanValue();
        }
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Boolean");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4Ln
    public boolean BbU() {
        Map map = this.A00;
        if (map == null || !map.containsKey("is_sticky")) {
            return false;
        }
        Object obj = map.get("is_sticky");
        if (obj != null) {
            return ((Boolean) obj).booleanValue();
        }
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Boolean");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4Ln
    public boolean Cq6() {
        return false;
    }

    @Override // p000X.C4Ln
    public boolean Cq9() {
        return false;
    }

    @Override // p000X.C4Ln
    public void D6d(int i) {
        throw AnonymousClass001.A0p();
    }
}
