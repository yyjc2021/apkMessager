package p000X;

/* renamed from: X.2Hs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49912Hs {
    public static final C49902Hr A00(Object obj) {
        if (obj == null) {
            throw AnonymousClass001.A0T("layout data must not be null.");
        }
        if (obj instanceof C49902Hr) {
            return (C49902Hr) obj;
        }
        throw AnonymousClass001.A0T(AbstractC10760Rg.A0k("RenderTreeNode layout data for Litho should be LithoLayoutData but was <cls>", AnonymousClass001.A0Y(obj), "</cls>"));
    }

    public final InterfaceC49842Hl A01(Object obj) {
        Object obj2 = ((obj == null || !(obj instanceof C49902Hr)) ? A00(obj) : (C49902Hr) obj).A06;
        if (obj2 == null) {
            return null;
        }
        if (obj2 instanceof InterfaceC49842Hl) {
            return (InterfaceC49842Hl) obj2;
        }
        throw AnonymousClass001.A0T(AbstractC10760Rg.A0k("Layout data was not InterStagePropsContainer but was <cls>", AnonymousClass001.A0Y(obj2), "</cls>"));
    }
}
