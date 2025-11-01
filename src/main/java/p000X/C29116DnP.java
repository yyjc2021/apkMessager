package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29116DnP extends C0RQ implements Function0 {
    public final /* synthetic */ C120855mo $lazyCollectionController;
    public final /* synthetic */ C2JG $selectedHighlight;
    public final /* synthetic */ long $startingTimeMsValue;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ C27547CxE $timelineController;
    public final /* synthetic */ C25224Bsb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29116DnP(C479229a c479229a, C2JG c2jg, C120855mo c120855mo, C25224Bsb c25224Bsb, C27547CxE c27547CxE, long j) {
        super(0);
        this.this$0 = c25224Bsb;
        this.$this_render = c479229a;
        this.$selectedHighlight = c2jg;
        this.$lazyCollectionController = c120855mo;
        this.$timelineController = c27547CxE;
        this.$startingTimeMsValue = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Object next;
        RecyclerView recyclerViewA00;
        MusicData musicData = this.this$0.A06;
        List listA13 = AbstractC22359AkK.A13(new Long[]{musicData.A02, musicData.A03, musicData.A04});
        float dimensionPixelSize = AbstractC165607oQ.A09(this.$this_render.A06).getDimensionPixelSize(C01882._name_removed__res_0x7f19000c) / 2.0f;
        C27547CxE c27547CxE = this.$timelineController;
        long j = this.$startingTimeMsValue;
        Iterator it = listA13.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            long jA07 = AnonymousClass001.A07(next);
            float f = c27547CxE.A04;
            if (AbstractC165607oQ.A01(j * f, jA07 * f) < dimensionPixelSize) {
                if (next != null && !C24750yX.areEqual(this.$selectedHighlight.A00(), next) && (recyclerViewA00 = this.$lazyCollectionController.A00()) != null) {
                    AbstractC41812Jo5.A01(recyclerViewA00, 3);
                }
            }
        }
        this.$selectedHighlight.A03(next);
        return null;
    }
}
