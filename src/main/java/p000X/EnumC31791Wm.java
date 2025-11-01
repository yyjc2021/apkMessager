package p000X;

import com.google.common.base.Equivalence;
import com.google.common.cache.LocalCache$Segment;
import java.lang.ref.ReferenceQueue;
import redex.C$StoreFenceHelper;

/* renamed from: X.1Wm */
/* loaded from: classes2.dex */
public abstract class EnumC31791Wm extends Enum {
    public static final EnumC31791Wm A00 = new EnumC31791Wm() { // from class: X.1Wn
        @Override // p000X.EnumC31791Wm
        public Equivalence A00() {
            return Equivalence.Equals.INSTANCE;
        }

        @Override // p000X.EnumC31791Wm
        public InterfaceC89394Ex A01(LocalCache$Segment localCache$Segment, AnonymousClass441 anonymousClass441, Object obj) {
            return new InterfaceC89394Ex(obj) { // from class: X.2cL
                public final Object A00;

                public C54782cL(Object obj2) {
                    this.A00 = obj2;
                }

                @Override // p000X.InterfaceC89394Ex
                public InterfaceC89394Ex AId(AnonymousClass441 queue, Object value, ReferenceQueue entry) {
                    return this;
                }

                @Override // p000X.InterfaceC89394Ex
                public AnonymousClass441 AmT() {
                    return null;
                }

                @Override // p000X.InterfaceC89394Ex
                public int BOZ() {
                    return 1;
                }

                @Override // p000X.InterfaceC89394Ex
                public boolean BV1() {
                    return true;
                }

                @Override // p000X.InterfaceC89394Ex
                public boolean BYo() {
                    return false;
                }

                @Override // p000X.InterfaceC89394Ex
                public void BmX(Object newValue) {
                }

                @Override // p000X.InterfaceC89394Ex
                public Object DLH() {
                    return this.A00;
                }

                @Override // p000X.InterfaceC89394Ex
                public Object get() {
                    return this.A00;
                }
            };
        }
    };
    public static final EnumC31791Wm A01 = new EnumC31791Wm() { // from class: X.1Wo
    };

    public EnumC31791Wm(String $enum$name, int $enum$ordinal) {
        super($enum$name, $enum$ordinal);
    }

    public Equivalence A00() {
        return Equivalence.Identity.INSTANCE;
    }

    public InterfaceC89394Ex A01(LocalCache$Segment localCache$Segment, AnonymousClass441 anonymousClass441, Object obj) {
        C74613bT c74613bT = new C74613bT(obj, localCache$Segment.valueReferenceQueue);
        c74613bT.A00 = anonymousClass441;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c74613bT;
    }
}
