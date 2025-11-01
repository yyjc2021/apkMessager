package p000X;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListPopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryLoaderResult;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import com.google.android.material.datepicker.SingleDateSelector;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class K1J implements AdapterView.OnItemClickListener {

    /* renamed from: $t */
    public final int f2332$t;
    public final Object A00;
    public final Object A01;

    public K1J(Object obj, Object obj2, int i) {
        this.f2332$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077 A[PHI: r0
      0x0077: PHI (r0v22 int) = (r0v21 int), (r0v34 int) binds: [B:15:0x0064, B:17:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.AdapterView.OnItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Object next;
        Function1 function1;
        Integer numValueOf;
        switch (this.f2332$t) {
            case 0:
                C40243J6g c40243J6g = (C40243J6g) this.A00;
                DialogInterface.OnClickListener onClickListener = c40243J6g.A07;
                AbstractDialogC36569HYz abstractDialogC36569HYz = ((C41643Jkz) this.A01).A0Q;
                onClickListener.onClick(abstractDialogC36569HYz, i);
                if (c40243J6g.A0O) {
                    return;
                }
                abstractDialogC36569HYz.dismiss();
                return;
            case 1:
                C37389HpR c37389HpR = (C37389HpR) this.A00;
                C37347HoQ c37347HoQ = c37389HpR.A04;
                c37347HoQ.setSelection(i);
                if (c37347HoQ.getOnItemClickListener() != null) {
                    c37347HoQ.performItemClick(view, i, c37389HpR.A01.getItemId(i));
                }
                c37389HpR.dismiss();
                return;
            case 2:
                C38495INo c38495INo = (C38495INo) this.A01;
                int i2 = 0;
                if (c38495INo.A03 != null) {
                    i2 = 1;
                    if (i == 0) {
                        function1 = c38495INo.A09;
                        numValueOf = null;
                    } else {
                        int i3 = i - i2;
                        List list = c38495INo.A05;
                        if (i3 < list.size()) {
                            function1 = c38495INo.A09;
                            numValueOf = Integer.valueOf(i3);
                        } else {
                            int size = i3 - list.size();
                            Collection collectionValues = c38495INo.A06.values();
                            C24750yX.A0G(collectionValues, 0);
                            if (collectionValues instanceof List) {
                                next = AbstractC12100Xa.A0a((List) collectionValues, size);
                            } else if (size >= 0) {
                                Iterator it = collectionValues.iterator();
                                int i4 = 0;
                                while (it.hasNext()) {
                                    next = it.next();
                                    int i5 = i4 + 1;
                                    if (size != i4) {
                                        i4 = i5;
                                    }
                                }
                                next = null;
                            } else {
                                next = null;
                            }
                            AbstractC22356AkH.A1S(next);
                        }
                    }
                    function1.invoke(numValueOf);
                }
                ((ListPopupWindow) this.A00).dismiss();
                return;
            case 3:
                JXT jxt = (JXT) this.A00;
                DialogInterface.OnClickListener onClickListener2 = jxt.A04;
                DialogInterface dialogInterface = ((C41642Jky) this.A01).A06;
                onClickListener2.onClick(dialogInterface, i);
                if (jxt.A0J) {
                    return;
                }
                dialogInterface.dismiss();
                return;
            case 4:
                C45148LTc c45148LTc = (C45148LTc) this.A00;
                if (view != c45148LTc.A00) {
                    MessengerPayHistoryLoaderResult messengerPayHistoryLoaderResult = c45148LTc.A06;
                    ImmutableList immutableList = messengerPayHistoryLoaderResult.A01;
                    if (immutableList == null) {
                        immutableList = messengerPayHistoryLoaderResult.A00;
                    }
                    E e = immutableList.get(i);
                    EnumC46559MFm enumC46559MFm = c45148LTc.A07;
                    int iOrdinal = enumC46559MFm.ordinal();
                    if (iOrdinal == 0) {
                        c45148LTc.A08.A02((PaymentTransaction) e);
                        return;
                    } else {
                        if (iOrdinal != 1 && iOrdinal != 2) {
                            throw AnonymousClass002.A05(enumC46559MFm, "Unknown MessengerPayHistoryMode provided ", AnonymousClass001.A0k());
                        }
                        c45148LTc.A08.A01(SY0.A0K, MG5.P2P, AbstractC36435HSq.A1J((InterfaceC50614ObU) e));
                        return;
                    }
                }
                return;
            default:
                MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) this.A01;
                C37280HmL c37280HmLA00 = materialCalendarGridView.A00();
                if (i < c37280HmLA00.A03.A01() || i > AbstractC36440HSv.A09(c37280HmLA00)) {
                    return;
                }
                InterfaceC44148Krs interfaceC44148Krs = ((C37511Hs6) this.A00).A04;
                Long item = materialCalendarGridView.A00().getItem(i);
                long jLongValue = item.longValue();
                C39312Imk c39312Imk = ((C42711KIj) interfaceC44148Krs).A00;
                if (c39312Imk.A04.A03.BcR(jLongValue)) {
                    ((SingleDateSelector) c39312Imk.A06).A00 = item;
                    Iterator it2 = ((AbstractC37435Hqb) c39312Imk).A00.iterator();
                    while (it2.hasNext()) {
                        ((AbstractC40278J7x) it2.next()).A01(((SingleDateSelector) c39312Imk.A06).A00);
                    }
                    c39312Imk.A02.A0H.A07();
                    RecyclerView recyclerView = c39312Imk.A03;
                    if (recyclerView != null) {
                        recyclerView.A0H.A07();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
