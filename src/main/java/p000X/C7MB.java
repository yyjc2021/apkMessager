package p000X;

import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.7MB, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7MB extends AbstractC187598s8 {
    public ImmutableList A00 = C18N.A0c();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC187598s8
    /* renamed from: A05, reason: merged with bridge method [inline-methods] */
    public final C7MC A00() {
        C6EM c6em;
        if (this.A00.isEmpty()) {
            throw AnonymousClass001.A0P("Submessages must be set and non-empty");
        }
        if (this instanceof C7M6) {
            C6BU c6bu = new C6BU(this);
            ((C7MC) c6bu).A00 = this.A00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6bu.A00 = C5W3.A0E;
            c6em = c6bu;
        } else {
            C6EM c6em2 = new C6EM(this);
            ((C7MC) c6em2).A00 = this.A00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6em2.A00 = C5W3.A06;
            c6em = c6em2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c6em;
    }

    public void A06(List list) {
        if ((this instanceof C7M6) && list.size() <= 1) {
            throw AnonymousClass001.A0L("MultiPhotoMessage must contain multiple photos!");
        }
    }
}
