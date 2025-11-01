package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.presence.api.model.Note;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* loaded from: classes7.dex */
public final class HLQ extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f2095$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HLQ(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        super(2);
        this.f2095$t = i;
        this.A03 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
        this.A01 = obj4;
        this.A04 = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i = this.f2095$t;
        Note note = (Note) obj;
        long jA07 = AnonymousClass001.A07(obj2);
        if (i != 0) {
            C24750yX.A0G(note, 0);
            String strA03 = C5QX.A03(note);
            C34672GdQ c34672GdQ = (C34672GdQ) AbstractC165617oR.A0o(this.A02);
            Message message = (Message) this.A01;
            List list = (List) this.A00;
            C34672GdQ.A00(((C5QX) this.A03).A00, null, message, c34672GdQ, Long.valueOf(jA07), this.A04, strA03, list);
        } else {
            C24750yX.A0G(note, 0);
            C5QX c5qx = (C5QX) this.A03;
            String strA032 = C5QX.A03(note);
            C30276EGe c30276EGeA02 = C5QX.A02(c5qx);
            Message message2 = (Message) this.A02;
            List list2 = (List) this.A00;
            int iA00 = C5QX.A00(C114085Wt.A00(message2.A1B));
            c30276EGeA02.A04(message2, Long.valueOf(jA07), this.A04, strA032, list2, iA00);
        }
        return C0Es.A00;
    }
}
