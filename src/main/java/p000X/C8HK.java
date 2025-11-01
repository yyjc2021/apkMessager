package p000X;

import android.view.ViewGroup;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.8HK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8HK extends C4K7 {
    public final List A00 = new ArrayList();
    public final Map A01;

    public C8HK(Map map) {
        this.A01 = map;
    }

    private final AbstractC200869fz A00(int i) {
        AbstractC200869fz abstractC200869fz = (AbstractC200869fz) this.A01.get(Integer.valueOf(i));
        if (abstractC200869fz != null) {
            return abstractC200869fz;
        }
        throw AnonymousClass001.A0P("No item definition found for given viewHolder");
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0F(C44C c44c) {
        AbstractC1928497y abstractC1928497y = (AbstractC1928497y) c44c;
        C24750yX.A0G(abstractC1928497y, 0);
        C02M.A05("GridAdapter.onViewRecycled", -930240099);
        try {
            if (!(A00(((C44C) abstractC1928497y).A01) instanceof C98Q)) {
                C98B c98b = (C98B) abstractC1928497y;
                C24750yX.A0G(c98b, 0);
                if (c98b.A00 != null) {
                    c98b.A00 = null;
                }
            }
            C02M.A00(2104701672);
        } catch (Throwable th) {
            C02M.A00(321194642);
            throw th;
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ boolean A0G(C44C c44c) {
        AbstractC1928497y abstractC1928497y = (AbstractC1928497y) c44c;
        C24750yX.A0G(abstractC1928497y, 0);
        A00(((C44C) abstractC1928497y).A01);
        C98B c98b = (C98B) abstractC1928497y;
        C24750yX.A0G(c98b, 0);
        if (c98b.A00 != null) {
            c98b.A00 = null;
        }
        return false;
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        AbstractC1928497y abstractC1928497y = (AbstractC1928497y) c44c;
        C24750yX.A0G(abstractC1928497y, 0);
        C02M.A05("GridAdapter.onBindViewHolder", 139602435);
        try {
            if (!(A00(((C44C) abstractC1928497y).A01) instanceof C98Q)) {
                C190058xK c190058xK = (C190058xK) this.A00.get(i);
                C98B c98b = (C98B) abstractC1928497y;
                C24750yX.A0G(c190058xK, 0);
                C24750yX.A0G(c98b, 1);
                if (!c190058xK.equals(c98b.A00)) {
                    c98b.A01.D2Z(UserKey.A00(Long.valueOf(c190058xK.A01)));
                    c98b.A00 = c190058xK;
                }
            }
            C02M.A00(1775988806);
        } catch (Throwable th) {
            C02M.A00(-783744089);
            throw th;
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        C02M.A05("GridAdapter.onCreateViewHolder", -1509047153);
        try {
            C98B c98bA00 = A00(i).A00(viewGroup);
            C02M.A00(-2018999724);
            return c98bA00;
        } catch (Throwable th) {
            C02M.A00(-716909832);
            throw th;
        }
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A00.size();
    }

    @Override // p000X.C4K7
    public long getItemId(int i) {
        return ((C190058xK) this.A00.get(i)).A01;
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        return ((C190058xK) this.A00.get(i)).A00;
    }
}
