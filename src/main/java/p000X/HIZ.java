package p000X;

import com.facebook.messaging.inbox.jewel.plugins.mention.clientnotificationgenerator.MentionJewelGenerator;
import com.facebook.messaging.search.repository.local.threadpk.SearchThreadPkRepository;
import com.facebook.presence.note.graphql.mutator.GraphQLNotesMutator;
import com.facebook.presence.note.graphql.repository.GraphQLNotesRepository;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaProcessor;
import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;

/* loaded from: classes7.dex */
public final class HIZ extends C0M7 {

    /* renamed from: $t */
    public final int f2076$t;
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HIZ(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f2076$t = i;
        this.A04 = obj;
    }

    public static void A00(Object obj, HIZ hiz) {
        hiz.A03 = obj;
        hiz.A00 |= Integer.MIN_VALUE;
    }

    public static boolean A01(int i, Object obj) {
        return (obj instanceof HIZ) && ((HIZ) obj).f2076$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        switch (this.f2076$t) {
            case 0:
                A00(obj, this);
                return ((MentionJewelGenerator) this.A04).A01(this);
            case 1:
                A00(obj, this);
                return ((SearchThreadPkRepository) this.A04).A00(this, 0L);
            case 2:
                A00(obj, this);
                return ((GraphQLNotesMutator) this.A04).A01(null, this, 0L);
            case 3:
                A00(obj, this);
                return ((GraphQLNotesRepository) this.A04).ATj(this, 0L);
            case 4:
                A00(obj, this);
                return ((GraphQLNotesRepository) this.A04).ATk(this, 0L);
            case 5:
                A00(obj, this);
                return MDCoreDeltaProcessor.A00(null, null, (MDCoreDeltaProcessor) this.A04, this);
            case 6:
                A00(obj, this);
                return ((MDCoreAuthoritativeStoreV1Impl) this.A04).DJ8(this, 0L);
            default:
                this.A04 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return C5U2.A01(this, null, 0L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HIZ(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.f2076$t = 7;
    }
}
