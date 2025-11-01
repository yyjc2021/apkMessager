package p000X;

import com.facebook.memorytimeline.MemoryTimeline;
import com.facebook.memorytimeline.MemoryTimelineSerializer;

/* renamed from: X.0pP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20190pP implements InterfaceC13230bV {
    public static MemoryTimeline A00;

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A0P;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        MemoryTimeline memoryTimeline = A00;
        if (memoryTimeline != null) {
            c19700oY.A0A(AbstractC19630oQ.A7f, MemoryTimelineSerializer.A00(memoryTimeline.AvP()));
        }
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
