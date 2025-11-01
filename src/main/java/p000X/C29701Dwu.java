package p000X;

import com.facebook.presence.api.model.NoteTypeEnum;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dwu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29701Dwu extends C0RQ implements Function1 {
    public final /* synthetic */ C26T $bubbleContent;
    public final /* synthetic */ float $maxHeight = 76.0f;
    public final /* synthetic */ NoteTypeEnum $noteType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29701Dwu(C26T c26t, NoteTypeEnum noteTypeEnum) {
        super(1);
        this.$noteType = noteTypeEnum;
        this.$bubbleContent = c26t;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C2H4 c2h4 = (C2H4) obj;
        boolean zA1b = AbstractC93734aB.A1b(c2h4);
        C29X c29xA0g = AbstractC22362AkN.A0g(AbstractC22361AkM.A0Q(C0RG.A15, zA1b ? 1 : 0, AbstractC22352AkD.A04(this.$maxHeight)), C0RG.A0C, true);
        long jA0C = AbstractC165627oS.A0C();
        C29X c29xA0Z = AbstractC22362AkN.A0Z(c29xA0g, AbstractC22353AkE.A0n(zA1b ? 1 : 0, jA0C), zA1b ? 1 : 0, AbstractC165617oR.A05());
        NoteTypeEnum noteTypeEnum = this.$noteType;
        C26T c26t = this.$bubbleContent;
        C41681s6 c41681s6 = c2h4.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (AbstractC56632gB.A00(noteTypeEnum)) {
            C22826AsK c22826AsKA05 = C22827AsL.A05(c2h4A0V.A00);
            c22826AsKA05.A2R(c26t);
            c22826AsKA05.A01.A09 = true;
            c22826AsKA05.A2P(12.0f);
            c2h4A0V.A00(c22826AsKA05.A2N());
        } else {
            c2h4A0V.A00(c26t);
        }
        AbstractC22354AkF.A1J(c41681s6, c2h4A0V, c2h4, c29xA0Z);
        return C0Es.A00;
    }
}
