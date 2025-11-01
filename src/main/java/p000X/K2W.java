package p000X;

import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.util.Pair;
import android.view.View;
import com.facebook.primitive.textinput.TextInputView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class K2W implements InterfaceC11410Uf {
    public final /* synthetic */ WeakReference A00;

    public K2W(WeakReference weakReference) {
        this.A00 = weakReference;
    }

    @Override // p000X.InterfaceC11410Uf
    public final C0UG COC(View view, C0UG c0ug) {
        Pair pairCreate;
        Pair pairCreate2;
        TextInputView textInputView;
        JRE jre;
        K2R k2r = K2R.A00;
        ClipData clipDataAew = c0ug.A00.Aew();
        C0UG c0ug2 = null;
        if (clipDataAew.getItemCount() == 1) {
            C0UG c0ug3 = c0ug;
            if (!k2r.test(clipDataAew.getItemAt(0))) {
                c0ug3 = null;
                c0ug2 = c0ug;
            }
            pairCreate2 = Pair.create(c0ug3, c0ug2);
        } else {
            ArrayList arrayListA0q = null;
            ArrayList arrayListA0q2 = null;
            for (int i = 0; i < clipDataAew.getItemCount(); i++) {
                ClipData.Item itemAt = clipDataAew.getItemAt(i);
                if (k2r.test(itemAt)) {
                    arrayListA0q = C18O.A0q(arrayListA0q);
                    arrayListA0q.add(itemAt);
                } else {
                    arrayListA0q2 = C18O.A0q(arrayListA0q2);
                    arrayListA0q2.add(itemAt);
                }
            }
            if (arrayListA0q == null) {
                pairCreate = Pair.create(null, clipDataAew);
            } else if (arrayListA0q2 == null) {
                pairCreate = Pair.create(clipDataAew, null);
            } else {
                ClipData clipData = new ClipData(new ClipDescription(clipDataAew.getDescription()), (ClipData.Item) arrayListA0q.get(0));
                for (int i2 = 1; i2 < arrayListA0q.size(); i2++) {
                    clipData.addItem((ClipData.Item) arrayListA0q.get(i2));
                }
                ClipData clipData2 = new ClipData(new ClipDescription(clipDataAew.getDescription()), (ClipData.Item) arrayListA0q2.get(0));
                for (int i3 = 1; i3 < arrayListA0q2.size(); i3++) {
                    clipData2.addItem((ClipData.Item) arrayListA0q2.get(i3));
                }
                pairCreate = Pair.create(clipData, clipData2);
            }
            if (pairCreate.first == null) {
                pairCreate2 = Pair.create(null, c0ug);
            } else if (pairCreate.second == null) {
                pairCreate2 = Pair.create(c0ug, null);
            } else {
                C0U9 c0u9 = new C0U9(c0ug);
                ClipData clipData3 = (ClipData) pairCreate.first;
                C0UA c0ua = c0u9.A00;
                c0ua.CxL(clipData3);
                C0UG c0ugACP = c0ua.ACP();
                C0U9 c0u92 = new C0U9(c0ug);
                ClipData clipData4 = (ClipData) pairCreate.second;
                C0UA c0ua2 = c0u92.A00;
                c0ua2.CxL(clipData4);
                pairCreate2 = Pair.create(c0ugACP, c0ua2.ACP());
            }
        }
        C24750yX.A0C(pairCreate2);
        C0UG c0ug4 = (C0UG) pairCreate2.first;
        C0UG c0ug5 = (C0UG) pairCreate2.second;
        if (c0ug4 != null) {
            WeakReference weakReference = this.A00;
            ClipData clipDataAew2 = c0ug4.A00.Aew();
            C24750yX.A0C(clipDataAew2);
            int itemCount = clipDataAew2.getItemCount();
            for (int i4 = 0; i4 < itemCount; i4++) {
                Uri uri = clipDataAew2.getItemAt(i4).getUri();
                if (uri != null && (textInputView = (TextInputView) weakReference.get()) != null && (jre = textInputView.A00) != null) {
                    C2IO.A01(new KXI(jre.A00, jre.A01, jre.A02, uri.toString()));
                }
            }
        }
        return c0ug5;
    }
}
