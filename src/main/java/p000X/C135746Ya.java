package p000X;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Ya */
/* loaded from: classes4.dex */
public final class C135746Ya {
    public ColorDrawable A00;
    public final View.OnDragListener A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C6YX A04;
    public final C6YY A05;
    public final C6YW A06;
    public final C6YZ A07;
    public final C6YV A08;
    public final EAJ A09;
    public final C0K4 A0A;
    public final String[] A0B;

    public C135746Ya(Fragment fragment, FbUserSession fbUserSession, C6YX c6yx, C6YY c6yy, C6YW c6yw, C6YZ c6yz, C6YV c6yv, EAJ eaj, String[] strArr) {
        C24750yX.A0G(fragment, 3);
        this.A02 = fbUserSession;
        this.A0B = strArr;
        this.A09 = eaj;
        this.A08 = c6yv;
        this.A06 = c6yw;
        this.A04 = c6yx;
        this.A05 = c6yy;
        this.A07 = c6yz;
        this.A0A = AnonymousClass016.A01(new C186568qF(fragment, 48));
        this.A03 = C273518x.A00(49287);
        this.A01 = new View.OnDragListener() { // from class: X.6Yb
            public ViewOnDragListenerC135756Yb() {
            }

            /* JADX WARN: Removed duplicated region for block: B:235:0x008f  */
            /* JADX WARN: Removed duplicated region for block: B:238:0x00cc  */
            @Override // android.view.View.OnDragListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final boolean onDrag(View view, DragEvent dragEvent) {
                C135746Ya c135746Ya;
                ColorDrawable colorDrawable;
                String strA0r;
                Uri uri;
                String string;
                DragAndDropPermissions dragAndDropPermissions = null;
                int action = dragEvent.getAction();
                if (action != 1) {
                    colorDrawable = null;
                    if (action == 3) {
                        C135746Ya c135746Ya2 = this.A00;
                        ClipData clipData = dragEvent.getClipData();
                        if (clipData != null && clipData.getItemCount() > 0) {
                            C6YZ c6yz2 = c135746Ya2.A07;
                            ClipDescription clipDescription = dragEvent.getClipDescription();
                            boolean zA0W = false;
                            if (clipDescription != null && clipDescription.getMimeTypeCount() == 1) {
                                String mimeType = dragEvent.getClipDescription().getMimeType(0);
                                C24750yX.A0C(mimeType);
                                zA0W = C24750yX.A0W("text/", 1, mimeType);
                            }
                            DragAndDropPermissions dragAndDropPermissionsRequestDragAndDropPermissions = c135746Ya2.A05.A00.requireActivity().requestDragAndDropPermissions(dragEvent);
                            boolean z = false;
                            if (dragAndDropPermissionsRequestDragAndDropPermissions != null) {
                                z = true;
                                dragAndDropPermissions = dragAndDropPermissionsRequestDragAndDropPermissions;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            ClipData clipData2 = dragEvent.getClipData();
                            if (clipData2 != null) {
                                if (zA0W) {
                                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                                    ClipData clipData3 = dragEvent.getClipData();
                                    ClipDescription clipDescription2 = dragEvent.getClipDescription();
                                    C24750yX.A0C(clipDescription2);
                                    if (clipDescription2.getMimeTypeCount() == 1) {
                                        String mimeType2 = clipDescription2.getMimeType(0);
                                        Set set = C6YZ.A01;
                                        if ((set instanceof Collection) && set.isEmpty()) {
                                            C6YV c6yv2 = c135746Ya2.A08;
                                            C93834aM c93834aM = c6yv2.A04;
                                            View viewFindViewById = c6yv2.A01.findViewById(R.id._name_removed__res_0x7f0b0549);
                                            C24750yX.A0C(viewFindViewById);
                                            c93834aM.A00(null, viewFindViewById, null, AbstractC93734aB.A0m(c6yv2.A02.BJM()), null, C18N.A0t(c6yv2.A00, 2132021826), null, -1, 1, false);
                                            c135746Ya2.A04.A00(linkedHashSet, clipData3.getItemCount());
                                            if (z) {
                                            }
                                        } else {
                                            Iterator it = set.iterator();
                                            while (it.hasNext()) {
                                                if (C24750yX.areEqual(it.next(), mimeType2)) {
                                                    C24750yX.A0F(clipData3);
                                                    C24750yX.A0G(clipData3, 0);
                                                    InterfaceC141096ir interfaceC141096ir = c6yz2.A00;
                                                    String strBIa = interfaceC141096ir.BIa();
                                                    CharSequence text = clipData3.getItemAt(0).getText();
                                                    if (text == null || (string = text.toString()) == null || (strA0r = AbstractC93744aC.A0r(string)) == null) {
                                                        strA0r = "";
                                                    }
                                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                                    if (strA0r.length() > 0) {
                                                        if (strBIa.length() > 0 && !strBIa.endsWith(" ")) {
                                                            sbA0k.append(" ");
                                                        }
                                                        sbA0k.append(strA0r);
                                                        interfaceC141096ir.A8n(C24750yX.A03(sbA0k));
                                                    }
                                                    C24750yX.A0C(sbA0k.toString());
                                                    int itemCount = clipData3.getItemCount();
                                                    for (int i = 0; i < itemCount; i++) {
                                                        ClipData.Item itemAt = clipData3.getItemAt(i);
                                                        if (itemAt != null && (uri = itemAt.getUri()) != null) {
                                                            String strA0B = ((C5VN) C273418w.A0D(c135746Ya2.A03)).A0B(uri);
                                                            C24750yX.A0F(strA0B);
                                                            linkedHashSet.add(strA0B);
                                                        }
                                                    }
                                                    c135746Ya2.A04.A00(linkedHashSet, clipData3.getItemCount());
                                                    if (z) {
                                                        dragAndDropPermissions.release();
                                                    }
                                                }
                                            }
                                            C6YV c6yv22 = c135746Ya2.A08;
                                            C93834aM c93834aM2 = c6yv22.A04;
                                            View viewFindViewById2 = c6yv22.A01.findViewById(R.id._name_removed__res_0x7f0b0549);
                                            C24750yX.A0C(viewFindViewById2);
                                            c93834aM2.A00(null, viewFindViewById2, null, AbstractC93734aB.A0m(c6yv22.A02.BJM()), null, C18N.A0t(c6yv22.A00, 2132021826), null, -1, 1, false);
                                            c135746Ya2.A04.A00(linkedHashSet, clipData3.getItemCount());
                                            if (z) {
                                            }
                                        }
                                    }
                                } else {
                                    C0K4 c0k4 = c135746Ya2.A0A;
                                    InterfaceC165107nL interfaceC165107nL = (InterfaceC165107nL) c0k4.getValue();
                                    String[] strArr2 = c135746Ya2.A0B;
                                    if (interfaceC165107nL.BRi(strArr2)) {
                                        C135746Ya.A00(clipData2, c135746Ya2);
                                    } else {
                                        InterfaceC165107nL interfaceC165107nL2 = (InterfaceC165107nL) c0k4.getValue();
                                        C6F3 c6f3 = new C6F3();
                                        c6f3.A00 = 2;
                                        interfaceC165107nL2.AHe(new RequestPermissionsConfig(c6f3), new C92T(clipData2, c135746Ya2, 1), strArr2);
                                    }
                                }
                            }
                        }
                    } else if (action == 4) {
                        C6YX c6yx2 = this.A00.A04;
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "composer_drag_and_drop");
                        if (c62112rgA0A.isSampled() && ((InterfaceC165107nL) c6yx2.A01.getValue()).BRi(c6yx2.A02) && C18N.A1X(C1CO.A08(), 2342159405832875072L)) {
                            c62112rgA0A.A7f("drag_type", "drag_end");
                            c62112rgA0A.Beo();
                        }
                    } else {
                        if (action != 5 && action != 6) {
                            return true;
                        }
                        c135746Ya = this.A00;
                    }
                    view.setBackground(colorDrawable);
                    return true;
                }
                c135746Ya = this.A00;
                C6YX c6yx3 = c135746Ya.A04;
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "composer_drag_and_drop");
                if (c62112rgA0A2.isSampled() && ((InterfaceC165107nL) c6yx3.A01.getValue()).BRi(c6yx3.A02) && C18N.A1X(C1CO.A08(), 2342159405832875072L)) {
                    c62112rgA0A2.A7f("drag_type", "drag_start");
                    c62112rgA0A2.Beo();
                }
                int iAk5 = c135746Ya.A09.BJM().B0P().Ak5();
                colorDrawable = c135746Ya.A00;
                if (colorDrawable == null || colorDrawable.getColor() != iAk5) {
                    colorDrawable = new ColorDrawable(iAk5);
                }
                c135746Ya.A00 = colorDrawable;
                view.setBackground(colorDrawable);
                return true;
            }
        };
    }

    public static final void A00(ClipData clipData, C135746Ya c135746Ya) {
        Uri uri;
        C5VO c5vo;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int itemCount = clipData.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            ClipData.Item itemAt = clipData.getItemAt(i);
            if (itemAt != null && (uri = itemAt.getUri()) != null) {
                String strA0B = ((C5VN) C273418w.A0D(c135746Ya.A03)).A0B(uri);
                C24750yX.A0F(strA0B);
                linkedHashSet.add(strA0B);
                if (AbstractC18140lj.A0d(strA0B, "image/", false)) {
                    c5vo = C5VO.A0G;
                } else if (AbstractC18140lj.A0d(strA0B, "video/", false)) {
                    c5vo = C5VO.A0I;
                } else if (AbstractC18140lj.A0d(strA0B, "audio/", false)) {
                    c5vo = C5VO.A04;
                }
                C5VS c5vs = new C5VS();
                c5vs.A0G = uri;
                c5vs.A0R = c5vo;
                arrayListA0t.add(AbstractC93734aB.A0p(c5vs));
            }
        }
        if (arrayListA0t.size() != clipData.getItemCount()) {
            C6YV c6yv = c135746Ya.A08;
            C93834aM c93834aM = c6yv.A04;
            View viewFindViewById = c6yv.A01.findViewById(R.id._name_removed__res_0x7f0b0549);
            C24750yX.A0C(viewFindViewById);
            c93834aM.A00(null, viewFindViewById, null, AbstractC93734aB.A0m(c6yv.A02.BJM()), null, C18N.A0t(c6yv.A00, 2132021825), null, -1, 1, false);
        }
        if (!arrayListA0t.isEmpty()) {
            C6YV c6yv2 = c135746Ya.A08;
            int size = arrayListA0t.size();
            C22732Aqe c22732Aqe = new C22732Aqe(44, linkedHashSet, c135746Ya, arrayListA0t);
            C93784aG c93784aG = c6yv2.A03;
            Context context = c6yv2.A00;
            C23061AwO c23061AwOA04 = c93784aG.A04(context);
            c23061AwOA04.A0J(context.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120033, size, AnonymousClass001.A1Z(size)));
            c23061AwOA04.A0D(new A6a(c22732Aqe, 0), 2132021824);
            c23061AwOA04.A08(new A6a(c22732Aqe, 1));
            c23061AwOA04.A03();
            return;
        }
        C6YX c6yx = c135746Ya.A04;
        long itemCount2 = clipData.getItemCount();
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "composer_drag_and_drop");
        if (c62112rgA0A.isSampled() && ((InterfaceC165107nL) c6yx.A01.getValue()).BRi(c6yx.A02) && C18N.A1X(C1CO.A08(), 2342159405832875072L)) {
            c62112rgA0A.A7f("drag_type", "drag_drop_no_supported_media");
            c62112rgA0A.A6X("media_count", Long.valueOf(itemCount2));
            c62112rgA0A.A7f("mime_type", C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, linkedHashSet, null));
            c62112rgA0A.Beo();
        }
    }
}
