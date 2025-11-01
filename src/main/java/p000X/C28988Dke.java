package p000X;

import androidx.room.TriggerBasedInvalidationTracker;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;

/* renamed from: X.Dke */
/* loaded from: classes6.dex */
public final class C28988Dke extends C0M7 {

    /* renamed from: $t */
    public final int f1412$t;
    public int A00;
    public int A01;
    public int A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28988Dke(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1412$t = i;
        this.A07 = obj;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f1412$t;
        this.A06 = obj;
        this.A02 |= Integer.MIN_VALUE;
        return i != 0 ? ((NotesMusicGrootComponent$Companion) this.A07).A05(null, null, this, 0) : TriggerBasedInvalidationTracker.A02(null, (TriggerBasedInvalidationTracker) this.A07, this, 0);
    }
}
