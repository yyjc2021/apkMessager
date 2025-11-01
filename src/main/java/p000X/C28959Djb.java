package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.Djb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28959Djb implements InterfaceC17470kT {
    public final /* synthetic */ int A00;
    public final /* synthetic */ QuickPerformanceLogger A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ C4D0 A03;

    public C28959Djb(QuickPerformanceLogger quickPerformanceLogger, String str, C4D0 c4d0, int i) {
        this.A01 = quickPerformanceLogger;
        this.A00 = i;
        this.A03 = c4d0;
        this.A02 = str;
    }

    @Override // p000X.InterfaceC17470kT
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        AbstractCollection abstractCollection = (AbstractCollection) obj;
        String str = this.A02;
        if (!(abstractCollection instanceof Collection) || !abstractCollection.isEmpty()) {
            Iterator it = abstractCollection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (C24750yX.areEqual(((CommunityCategory) it.next()).A01, str)) {
                    this.A01.markerEnd(this.A00, (short) 2);
                    AbstractC42831uN.A04(null, this.A03);
                    break;
                }
            }
        }
        return C0Es.A00;
    }
}
