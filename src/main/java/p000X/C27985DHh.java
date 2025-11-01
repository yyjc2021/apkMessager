package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.xapp.messaging.threadview.model.doc.Doc;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.DHh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27985DHh implements C48Y {

    /* renamed from: $t */
    public final int f1219$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C27985DHh(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1219$t = i;
        this.A03 = obj3;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj4;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) throws IOException {
        if (this.f1219$t != 0) {
            Uri uri = (Uri) obj;
            C03G c03g = (C03G) this.A02;
            InputStream inputStreamOpenInputStream = uri != null ? ((C48654NEs) this.A03).A00.getContentResolver().openInputStream(uri) : null;
            c03g.element = inputStreamOpenInputStream;
            C48654NEs.A01((Doc) this.A00, (C48654NEs) this.A03, inputStreamOpenInputStream);
            InputStream inputStream = (InputStream) c03g.element;
            if (inputStream != null) {
                inputStream.close();
                return;
            }
            return;
        }
        CP8 cp8 = (CP8) obj;
        if (cp8 instanceof C93844aN) {
            List list = (List) ((C93844aN) cp8).A00;
            CRB crb = (CRB) this.A03;
            Context context = (Context) this.A00;
            Object obj2 = this.A02;
            Object obj3 = this.A01;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1E6.A0E(new C28524DcE(2, context, obj3, crb, obj2), ((CWF) AbstractC29061Hl.A06(crb.A00, 82240)).A00(context, AnonymousClass001.A0h(it)), AbstractC93734aB.A1F(16408));
            }
        }
    }
}
