package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.7qw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166857qw extends C0RQ implements Function0 {
    public static final C166857qw A00 = new C166857qw();

    public C166857qw() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        final InterfaceC22133AgJ[] interfaceC22133AgJArr = {new C169667wL(), C170397xW.A00};
        return new C170417xY(C166847qv.A00, new InterfaceC22133AgJ(interfaceC22133AgJArr) { // from class: X.7xX
            public final List A00;

            {
                List listA0D = AbstractC061004r.A0D(interfaceC22133AgJArr);
                this.A00 = listA0D;
                if (listA0D.isEmpty()) {
                    throw AnonymousClass001.A0L("Must provide at least one rule");
                }
            }

            @Override // p000X.InterfaceC22133AgJ
            public /* synthetic */ C1GB AlU(FbUserSession fbUserSession) {
                return null;
            }

            @Override // p000X.InterfaceC22133AgJ
            public boolean BWl(Object obj) {
                List list = this.A00;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (!((InterfaceC22133AgJ) it.next()).BWl(obj)) {
                            return false;
                        }
                    }
                }
                return true;
            }
        });
    }
}
