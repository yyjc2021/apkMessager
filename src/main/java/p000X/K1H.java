package p000X;

import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import androidx.appcompat.widget.SearchView;
import com.facebook.messaging.business.commerce.model.retail.Receipt;
import com.facebook.messaging.neue.contactpicker.ContactPickerParams;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class K1H implements AdapterView.OnItemClickListener {

    /* renamed from: $t */
    public final int f2331$t;
    public final Object A00;

    public K1H(Object obj, int i) {
        this.f2331$t = i;
        this.A00 = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        InterfaceC44448Kwq interfaceC44448Kwq;
        InterfaceC44448Kwq interfaceC44448Kwq2;
        Object item;
        long selectedItemId = j;
        int selectedItemPosition = i;
        View selectedView = view;
        switch (this.f2331$t) {
            case 0:
                ((SearchView) this.A00).onItemClicked(i, 0, null);
                break;
            case 1:
                C32401FFp c32401FFp = (C32401FFp) this.A00;
                Object item2 = c32401FFp.A00.getItem(i);
                C33846Fwo c33846Fwo = c32401FFp.A02;
                if (c33846Fwo != null) {
                    Preconditions.checkNotNull(item2);
                    InterfaceC36419HRz interfaceC36419HRz = (InterfaceC36419HRz) item2;
                    C30601EVp c30601EVp = c33846Fwo.A00;
                    InterfaceC44298KuJ interfaceC44298KuJ = c30601EVp.A0G;
                    if (interfaceC44298KuJ != null) {
                        if (c30601EVp.A07.A00 != c30601EVp.A06 && (interfaceC44448Kwq2 = c30601EVp.A0H) != null) {
                            interfaceC44448Kwq2.Bb3();
                        }
                        interfaceC44298KuJ.CRB(interfaceC36419HRz);
                    }
                    ContactPickerParams contactPickerParams = c30601EVp.A0F;
                    if (!contactPickerParams.A0F && contactPickerParams.A0J && (c30601EVp.A07.A00 == c30601EVp.A06 || ((interfaceC44448Kwq = c30601EVp.A0H) != null && interfaceC44448Kwq.Bb3()))) {
                        InterfaceC44448Kwq interfaceC44448Kwq3 = c30601EVp.A0H;
                        if (interfaceC44448Kwq3 != null) {
                            interfaceC44448Kwq3.AFt();
                            break;
                        }
                    } else {
                        AbstractC22359AkK.A1A(c30601EVp.requireView(), c30601EVp.A02);
                        break;
                    }
                }
                break;
            case 2:
                Receipt receipt = ((C39239IkC) selectedView).A01;
                if (receipt != null) {
                    IY6 iy6 = (IY6) this.A00;
                    AbstractC36435HSq.A10(iy6.A08).A06().A0B(iy6.getContext(), IY9.A02(iy6.getContext(), receipt.A0E));
                    break;
                }
                break;
            case 3:
                I00 i00 = (I00) this.A00;
                i00.A06.ByT((KQC) i00.A01.getItem(i));
                i00.A05.setText("");
                i00.A07();
                break;
            default:
                C37373How c37373How = (C37373How) this.A00;
                if (i < 0) {
                    K24 k24 = c37373How.A02;
                    item = !k24.A09.isShowing() ? null : k24.A0A.getSelectedItem();
                } else {
                    item = c37373How.getAdapter().getItem(i);
                }
                C37373How.A00(c37373How, item);
                AdapterView.OnItemClickListener onItemClickListener = c37373How.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        K24 k242 = c37373How.A02;
                        selectedView = !k242.A09.isShowing() ? null : k242.A0A.getSelectedView();
                        PopupWindow popupWindow = k242.A09;
                        selectedItemPosition = !popupWindow.isShowing() ? -1 : k242.A0A.getSelectedItemPosition();
                        selectedItemId = !popupWindow.isShowing() ? Long.MIN_VALUE : k242.A0A.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(c37373How.A02.A0A, selectedView, selectedItemPosition, selectedItemId);
                }
                c37373How.A02.dismiss();
                break;
        }
    }
}
