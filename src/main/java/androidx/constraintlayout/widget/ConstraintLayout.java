package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.resources.compat.RedexResourcesCompat;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.mapbox.mapboxsdk.C0424R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import p000X.AbstractC10760Rg;
import p000X.AbstractC125615vh;
import p000X.AbstractC125705vr;
import p000X.AbstractC76803hP;
import p000X.AbstractC84433wA;
import p000X.AbstractC91034Mu;
import p000X.AbstractC92264Ta;
import p000X.AbstractC92694Vo;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C125605vf;
import p000X.C125625vi;
import p000X.C125635vj;
import p000X.C18N;
import p000X.C18O;
import p000X.C4Nn;
import p000X.C4Np;
import p000X.C4OE;
import p000X.C4OH;
import p000X.C4OJ;
import p000X.C4OK;
import p000X.C4OL;
import p000X.C4UM;
import p000X.C84273vu;
import p000X.C84293vw;
import p000X.C84303vx;
import p000X.C84323vz;
import p000X.C84333w0;
import p000X.C84423w9;
import p000X.C91044Mv;
import p000X.C91174Nk;
import p000X.C91184Nl;
import p000X.C91194Nm;
import p000X.C91204No;
import p000X.C92104Si;
import p000X.C92204St;
import p000X.C92244Sy;
import p000X.InterfaceC93144Ya;
import p000X.InterfaceC93214Yh;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public class ConstraintLayout extends ViewGroup {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public SparseArray A06;
    public SparseArray A07;
    public C84273vu A08;
    public C84423w9 A09;
    public C92104Si A0A;
    public C4Np A0B;
    public ArrayList A0C;
    public HashMap A0D;
    public boolean A0E;

    public ConstraintLayout(Context context) throws XmlPullParserException, Resources.NotFoundException, NumberFormatException, IOException {
        super(context);
        boolean zA01 = C84273vu.A01(this);
        AbstractC76803hP.A0Q(this, zA01 ? 1 : 0);
        this.A0B = null;
        C84423w9.A00(this);
        A01(null, zA01 ? 1 : 0, zA01 ? 1 : 0);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:848|529|(9:531|(0)|536|832|540|(2:(2:543|(1:(3:546|767|768)(1:859))(2:547|548))(2:766|880)|769)|852|790|842)(1:538)|533|(1:535)(1:537)|536|832|540|(0)|852|790|842) */
    /* JADX WARN: Code restructure failed: missing block: B:788:0x0743, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:789:0x0744, code lost:
    
        android.util.Log.e("ConstraintSet", "Error parsing XML resource", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:839:0x0046, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:841:0x0046, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:881:0x06f1, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:542:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x011b A[Catch: IOException | XmlPullParserException -> 0x0743, IOException | XmlPullParserException -> 0x0883, IOException | XmlPullParserException -> 0x0883, TryCatch #0 {IOException | XmlPullParserException -> 0x0743, blocks: (B:540:0x00bd, B:767:0x06e0, B:768:0x06ee, B:770:0x06f7, B:773:0x0700, B:781:0x071a, B:776:0x0709, B:779:0x0712, B:769:0x06f1, B:547:0x00d3, B:548:0x00db, B:550:0x00e0, B:552:0x00e8, B:553:0x00f2, B:562:0x011b, B:565:0x0137, B:567:0x013d, B:569:0x0143, B:571:0x0149, B:603:0x01f7, B:574:0x015f, B:576:0x0169, B:578:0x0177, B:581:0x0186, B:584:0x0195, B:587:0x01af, B:590:0x01bd, B:593:0x01cd, B:596:0x01dc, B:599:0x01e7, B:601:0x01ef, B:602:0x01f3, B:606:0x01ff, B:607:0x0214, B:782:0x072a, B:787:0x0742, B:556:0x00fb, B:558:0x0103, B:559:0x0111, B:608:0x0219, B:610:0x0221, B:611:0x0231, B:614:0x023b, B:616:0x0250, B:617:0x025a, B:631:0x02cb, B:619:0x025e, B:620:0x0269, B:621:0x0272, B:622:0x027b, B:623:0x0284, B:624:0x028d, B:625:0x0296, B:626:0x029f, B:627:0x02a8, B:628:0x02b1, B:629:0x02ba, B:630:0x02c3, B:632:0x02ce, B:783:0x072f, B:633:0x02d3, B:636:0x02dd, B:638:0x02f2, B:640:0x02f8, B:648:0x0328, B:642:0x0303, B:645:0x0315, B:647:0x0320, B:649:0x032b, B:784:0x0734, B:650:0x0330, B:652:0x0338, B:653:0x0342, B:656:0x034c, B:658:0x0361, B:659:0x036b, B:682:0x03f4, B:661:0x0370, B:662:0x0379, B:663:0x0382, B:665:0x038a, B:666:0x038e, B:667:0x0391, B:668:0x039a, B:669:0x03a1, B:670:0x03aa, B:671:0x03b3, B:672:0x03bc, B:673:0x03c5, B:674:0x03ce, B:676:0x03d6, B:678:0x03da, B:681:0x03ef, B:680:0x03e8, B:683:0x03f8, B:785:0x0739, B:684:0x03fd, B:687:0x0407, B:689:0x041c, B:690:0x0426, B:691:0x0429, B:693:0x0430, B:694:0x0433, B:695:0x0439, B:764:0x06d4, B:696:0x0454, B:697:0x045b, B:698:0x0465, B:699:0x046d, B:700:0x0477, B:701:0x0481, B:702:0x048b, B:703:0x0495, B:704:0x049f, B:705:0x04a9, B:706:0x04b3, B:707:0x04bd, B:708:0x04c7, B:709:0x04d1, B:710:0x04db, B:711:0x04e5, B:712:0x04ef, B:713:0x04f9, B:714:0x0501, B:715:0x050b, B:716:0x0515, B:717:0x051e, B:718:0x0526, B:719:0x052e, B:720:0x0538, B:721:0x0542, B:722:0x054c, B:723:0x0551, B:724:0x0556, B:725:0x0560, B:726:0x056a, B:727:0x0574, B:728:0x057e, B:729:0x0588, B:730:0x0592, B:731:0x059c, B:732:0x05a6, B:733:0x05b0, B:734:0x05ba, B:735:0x05c4, B:736:0x05ce, B:737:0x05d8, B:738:0x05e2, B:739:0x05ec, B:740:0x05f6, B:741:0x0600, B:742:0x060a, B:743:0x0614, B:744:0x061e, B:745:0x0628, B:746:0x0632, B:747:0x063c, B:748:0x0646, B:749:0x0650, B:750:0x0659, B:751:0x0662, B:752:0x066b, B:753:0x0674, B:754:0x067d, B:755:0x0686, B:756:0x068f, B:757:0x0698, B:758:0x06a1, B:759:0x06aa, B:760:0x06b1, B:761:0x06ba, B:762:0x06c3, B:763:0x06cc, B:765:0x06d8, B:786:0x073e, B:766:0x06dc), top: B:832:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:680:0x03e8 A[Catch: IOException | XmlPullParserException -> 0x0743, IOException | XmlPullParserException -> 0x0883, IOException | XmlPullParserException -> 0x0883, TryCatch #0 {IOException | XmlPullParserException -> 0x0743, blocks: (B:540:0x00bd, B:767:0x06e0, B:768:0x06ee, B:770:0x06f7, B:773:0x0700, B:781:0x071a, B:776:0x0709, B:779:0x0712, B:769:0x06f1, B:547:0x00d3, B:548:0x00db, B:550:0x00e0, B:552:0x00e8, B:553:0x00f2, B:562:0x011b, B:565:0x0137, B:567:0x013d, B:569:0x0143, B:571:0x0149, B:603:0x01f7, B:574:0x015f, B:576:0x0169, B:578:0x0177, B:581:0x0186, B:584:0x0195, B:587:0x01af, B:590:0x01bd, B:593:0x01cd, B:596:0x01dc, B:599:0x01e7, B:601:0x01ef, B:602:0x01f3, B:606:0x01ff, B:607:0x0214, B:782:0x072a, B:787:0x0742, B:556:0x00fb, B:558:0x0103, B:559:0x0111, B:608:0x0219, B:610:0x0221, B:611:0x0231, B:614:0x023b, B:616:0x0250, B:617:0x025a, B:631:0x02cb, B:619:0x025e, B:620:0x0269, B:621:0x0272, B:622:0x027b, B:623:0x0284, B:624:0x028d, B:625:0x0296, B:626:0x029f, B:627:0x02a8, B:628:0x02b1, B:629:0x02ba, B:630:0x02c3, B:632:0x02ce, B:783:0x072f, B:633:0x02d3, B:636:0x02dd, B:638:0x02f2, B:640:0x02f8, B:648:0x0328, B:642:0x0303, B:645:0x0315, B:647:0x0320, B:649:0x032b, B:784:0x0734, B:650:0x0330, B:652:0x0338, B:653:0x0342, B:656:0x034c, B:658:0x0361, B:659:0x036b, B:682:0x03f4, B:661:0x0370, B:662:0x0379, B:663:0x0382, B:665:0x038a, B:666:0x038e, B:667:0x0391, B:668:0x039a, B:669:0x03a1, B:670:0x03aa, B:671:0x03b3, B:672:0x03bc, B:673:0x03c5, B:674:0x03ce, B:676:0x03d6, B:678:0x03da, B:681:0x03ef, B:680:0x03e8, B:683:0x03f8, B:785:0x0739, B:684:0x03fd, B:687:0x0407, B:689:0x041c, B:690:0x0426, B:691:0x0429, B:693:0x0430, B:694:0x0433, B:695:0x0439, B:764:0x06d4, B:696:0x0454, B:697:0x045b, B:698:0x0465, B:699:0x046d, B:700:0x0477, B:701:0x0481, B:702:0x048b, B:703:0x0495, B:704:0x049f, B:705:0x04a9, B:706:0x04b3, B:707:0x04bd, B:708:0x04c7, B:709:0x04d1, B:710:0x04db, B:711:0x04e5, B:712:0x04ef, B:713:0x04f9, B:714:0x0501, B:715:0x050b, B:716:0x0515, B:717:0x051e, B:718:0x0526, B:719:0x052e, B:720:0x0538, B:721:0x0542, B:722:0x054c, B:723:0x0551, B:724:0x0556, B:725:0x0560, B:726:0x056a, B:727:0x0574, B:728:0x057e, B:729:0x0588, B:730:0x0592, B:731:0x059c, B:732:0x05a6, B:733:0x05b0, B:734:0x05ba, B:735:0x05c4, B:736:0x05ce, B:737:0x05d8, B:738:0x05e2, B:739:0x05ec, B:740:0x05f6, B:741:0x0600, B:742:0x060a, B:743:0x0614, B:744:0x061e, B:745:0x0628, B:746:0x0632, B:747:0x063c, B:748:0x0646, B:749:0x0650, B:750:0x0659, B:751:0x0662, B:752:0x066b, B:753:0x0674, B:754:0x067d, B:755:0x0686, B:756:0x068f, B:757:0x0698, B:758:0x06a1, B:759:0x06aa, B:760:0x06b1, B:761:0x06ba, B:762:0x06c3, B:763:0x06cc, B:765:0x06d8, B:786:0x073e, B:766:0x06dc), top: B:832:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:853:0x072a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00(int i) throws XmlPullParserException, Resources.NotFoundException, NumberFormatException, IOException {
        int identifier;
        int eventType;
        RuntimeException runtimeExceptionA0H;
        StringBuilder sbA0k;
        String str;
        Context context = getContext();
        C92104Si c92104Si = new C92104Si();
        c92104Si.A01 = new SparseArray();
        c92104Si.A00 = new SparseArray();
        c92104Si.A02 = this;
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            C92204St c92204St = null;
            for (int eventType2 = xml.getEventType(); eventType2 != 1; eventType2 = xml.next()) {
                if (eventType2 == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                C4Np c4Np = new C4Np();
                                int attributeCount = xml.getAttributeCount();
                                int i2 = 0;
                                while (true) {
                                    if (i2 < attributeCount) {
                                        String attributeName = xml.getAttributeName(i2);
                                        String attributeValue = xml.getAttributeValue(i2);
                                        if (attributeName == null || attributeValue == null || !"id".equals(attributeName)) {
                                            i2++;
                                        } else {
                                            if (attributeValue.contains("/")) {
                                                identifier = RedexResourcesCompat.getIdentifier(context.getResources(), attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName());
                                                if (identifier == -1) {
                                                }
                                                C91204No c91204NoA03 = null;
                                                for (eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                                                    if (eventType == 0) {
                                                        xml.getName();
                                                    } else if (eventType == 2) {
                                                        String name2 = xml.getName();
                                                        switch (name2.hashCode()) {
                                                            case -2025855158:
                                                                if (name2.equals("Layout")) {
                                                                    if (c91204NoA03 != null) {
                                                                        C91194Nm c91194Nm = c91204NoA03.A03;
                                                                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xml), AbstractC84433wA.A04);
                                                                        c91194Nm.A12 = true;
                                                                        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                                                                        for (int i3 = 0; i3 < indexCount; i3++) {
                                                                            int index = typedArrayObtainStyledAttributes.getIndex(i3);
                                                                            SparseIntArray sparseIntArray = C91194Nm.A16;
                                                                            int i4 = sparseIntArray.get(index);
                                                                            switch (i4) {
                                                                                case 1:
                                                                                    c91194Nm.A09 = C4Np.A00(typedArrayObtainStyledAttributes, index, c91194Nm.A09);
                                                                                    break;
                                                                                case 2:
                                                                                    c91194Nm.A0C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0C);
                                                                                    break;
                                                                                case 3:
                                                                                    c91194Nm.A0D = C4Np.A00(typedArrayObtainStyledAttributes, index, c91194Nm.A0D);
                                                                                    break;
                                                                                case 4:
                                                                                    c91194Nm.A0E = C4Np.A00(typedArrayObtainStyledAttributes, index, c91194Nm.A0E);
                                                                                    break;
                                                                                case 5:
                                                                                    c91194Nm.A0w = typedArrayObtainStyledAttributes.getString(index);
                                                                                    break;
                                                                                case 6:
                                                                                    c91194Nm.A0H = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c91194Nm.A0H);
                                                                                    break;
                                                                                case 7:
                                                                                    c91194Nm.A0I = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c91194Nm.A0I);
                                                                                    break;
                                                                                case 8:
                                                                                    c91194Nm.A0J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0J);
                                                                                    break;
                                                                                case 9:
                                                                                    c91194Nm.A0K = C4Np.A00(typedArrayObtainStyledAttributes, index, c91194Nm.A0K);
                                                                                    break;
                                                                                case 10:
                                                                                    c91194Nm.A0L = C4Np.A00(typedArrayObtainStyledAttributes, index, c91194Nm.A0L);
                                                                                    break;
                                                                                case 11:
                                                                                    c91194Nm.A0N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0N);
                                                                                    break;
                                                                                case 12:
                                                                                    c91194Nm.A0O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0O);
                                                                                    break;
                                                                                case 13:
                                                                                    c91194Nm.A0P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0P);
                                                                                    break;
                                                                                case 14:
                                                                                    c91194Nm.A0Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0Q);
                                                                                    break;
                                                                                case 15:
                                                                                    c91194Nm.A0R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0R);
                                                                                    break;
                                                                                case 16:
                                                                                    c91194Nm.A0S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0S);
                                                                                    break;
                                                                                case 17:
                                                                                    c91194Nm.A0T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c91194Nm.A0T);
                                                                                    break;
                                                                                case 18:
                                                                                    c91194Nm.A0U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c91194Nm.A0U);
                                                                                    break;
                                                                                case 19:
                                                                                    c91194Nm.A01 = typedArrayObtainStyledAttributes.getFloat(index, c91194Nm.A01);
                                                                                    break;
                                                                                case 20:
                                                                                    c91194Nm.A03 = typedArrayObtainStyledAttributes.getFloat(index, c91194Nm.A03);
                                                                                    break;
                                                                                case 21:
                                                                                    c91194Nm.A0e = typedArrayObtainStyledAttributes.getLayoutDimension(index, c91194Nm.A0e);
                                                                                    break;
                                                                                case 22:
                                                                                    c91194Nm.A0g = typedArrayObtainStyledAttributes.getLayoutDimension(index, c91194Nm.A0g);
                                                                                    break;
                                                                                case 23:
                                                                                    c91194Nm.A0Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0Z);
                                                                                    break;
                                                                                case 24:
                                                                                    c91194Nm.A0a = C4Np.A00(typedArrayObtainStyledAttributes, index, c91194Nm.A0a);
                                                                                    break;
                                                                                case 25:
                                                                                    c91194Nm.A0b = C4Np.A00(typedArrayObtainStyledAttributes, index, c91194Nm.A0b);
                                                                                    break;
                                                                                case 26:
                                                                                    c91194Nm.A0i = typedArrayObtainStyledAttributes.getInt(index, c91194Nm.A0i);
                                                                                    break;
                                                                                case 27:
                                                                                    c91194Nm.A0j = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0j);
                                                                                    break;
                                                                                case 28:
                                                                                    c91194Nm.A0k = C4Np.A00(typedArrayObtainStyledAttributes, index, c91194Nm.A0k);
                                                                                    break;
                                                                                case 29:
                                                                                    c91194Nm.A0l = C4Np.A00(typedArrayObtainStyledAttributes, index, c91194Nm.A0l);
                                                                                    break;
                                                                                case 30:
                                                                                    c91194Nm.A0m = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0m);
                                                                                    break;
                                                                                case 31:
                                                                                    c91194Nm.A0n = C4Np.A00(typedArrayObtainStyledAttributes, index, c91194Nm.A0n);
                                                                                    break;
                                                                                case 32:
                                                                                    c91194Nm.A0o = C4Np.A00(typedArrayObtainStyledAttributes, index, c91194Nm.A0o);
                                                                                    break;
                                                                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                                                                    c91194Nm.A0p = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0p);
                                                                                    break;
                                                                                case 34:
                                                                                    c91194Nm.A0q = C4Np.A00(typedArrayObtainStyledAttributes, index, c91194Nm.A0q);
                                                                                    break;
                                                                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                                                                    c91194Nm.A0r = C4Np.A00(typedArrayObtainStyledAttributes, index, c91194Nm.A0r);
                                                                                    break;
                                                                                case 36:
                                                                                    c91194Nm.A05 = typedArrayObtainStyledAttributes.getFloat(index, c91194Nm.A05);
                                                                                    break;
                                                                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                                                                    c91194Nm.A04 = typedArrayObtainStyledAttributes.getFloat(index, c91194Nm.A04);
                                                                                    break;
                                                                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                                                                    c91194Nm.A06 = typedArrayObtainStyledAttributes.getFloat(index, c91194Nm.A06);
                                                                                    break;
                                                                                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                                                                    c91194Nm.A0Y = typedArrayObtainStyledAttributes.getInt(index, c91194Nm.A0Y);
                                                                                    break;
                                                                                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                                                                    c91194Nm.A0s = typedArrayObtainStyledAttributes.getInt(index, c91194Nm.A0s);
                                                                                    break;
                                                                                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                                                                    C4Np.A05(typedArrayObtainStyledAttributes, c91194Nm, index, 0);
                                                                                    break;
                                                                                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                                                                    C4Np.A05(typedArrayObtainStyledAttributes, c91194Nm, index, 1);
                                                                                    break;
                                                                                default:
                                                                                    switch (i4) {
                                                                                        case 61:
                                                                                            c91194Nm.A0F = C4Np.A00(typedArrayObtainStyledAttributes, index, c91194Nm.A0F);
                                                                                            break;
                                                                                        case 62:
                                                                                            c91194Nm.A0G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0G);
                                                                                            break;
                                                                                        case StringTreeSet.PAYLOAD_MASK /* 63 */:
                                                                                            c91194Nm.A00 = typedArrayObtainStyledAttributes.getFloat(index, c91194Nm.A00);
                                                                                            break;
                                                                                        default:
                                                                                            switch (i4) {
                                                                                                case 69:
                                                                                                    c91194Nm.A07 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                                                                    break;
                                                                                                case 70:
                                                                                                    c91194Nm.A02 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                                                                    break;
                                                                                                case 71:
                                                                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                                                                    break;
                                                                                                case 72:
                                                                                                    c91194Nm.A0c = typedArrayObtainStyledAttributes.getInt(index, c91194Nm.A0c);
                                                                                                    break;
                                                                                                case 73:
                                                                                                    c91194Nm.A0d = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0d);
                                                                                                    break;
                                                                                                case 74:
                                                                                                    c91194Nm.A0y = typedArrayObtainStyledAttributes.getString(index);
                                                                                                    break;
                                                                                                case 75:
                                                                                                    c91194Nm.A13 = typedArrayObtainStyledAttributes.getBoolean(index, c91194Nm.A13);
                                                                                                    break;
                                                                                                case 76:
                                                                                                    c91194Nm.A0h = typedArrayObtainStyledAttributes.getInt(index, c91194Nm.A0h);
                                                                                                    break;
                                                                                                case 77:
                                                                                                    c91194Nm.A0B = C4Np.A00(typedArrayObtainStyledAttributes, index, c91194Nm.A0B);
                                                                                                    break;
                                                                                                case 78:
                                                                                                    c91194Nm.A0A = C4Np.A00(typedArrayObtainStyledAttributes, index, c91194Nm.A0A);
                                                                                                    break;
                                                                                                case 79:
                                                                                                    c91194Nm.A0M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0M);
                                                                                                    break;
                                                                                                case 80:
                                                                                                    c91194Nm.A08 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A08);
                                                                                                    break;
                                                                                                case 81:
                                                                                                    c91194Nm.A0t = typedArrayObtainStyledAttributes.getInt(index, c91194Nm.A0t);
                                                                                                    break;
                                                                                                case 82:
                                                                                                    c91194Nm.A0V = typedArrayObtainStyledAttributes.getInt(index, c91194Nm.A0V);
                                                                                                    break;
                                                                                                case 83:
                                                                                                    c91194Nm.A0W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0W);
                                                                                                    break;
                                                                                                case 84:
                                                                                                    c91194Nm.A0u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0u);
                                                                                                    break;
                                                                                                case 85:
                                                                                                    c91194Nm.A0X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0X);
                                                                                                    break;
                                                                                                case 86:
                                                                                                    c91194Nm.A0v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c91194Nm.A0v);
                                                                                                    break;
                                                                                                case 87:
                                                                                                    c91194Nm.A10 = typedArrayObtainStyledAttributes.getBoolean(index, c91194Nm.A10);
                                                                                                    break;
                                                                                                case 88:
                                                                                                    c91194Nm.A0z = typedArrayObtainStyledAttributes.getBoolean(index, c91194Nm.A0z);
                                                                                                    break;
                                                                                                case 89:
                                                                                                    c91194Nm.A0x = typedArrayObtainStyledAttributes.getString(index);
                                                                                                    break;
                                                                                                case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                                                                                                    c91194Nm.A11 = typedArrayObtainStyledAttributes.getBoolean(index, c91194Nm.A11);
                                                                                                    break;
                                                                                                case 91:
                                                                                                    sbA0k = AnonymousClass001.A0k();
                                                                                                    str = "unused attribute 0x";
                                                                                                    sbA0k.append(str);
                                                                                                    C18N.A1Q(sbA0k, index);
                                                                                                    sbA0k.append("   ");
                                                                                                    sbA0k.append(sparseIntArray.get(index));
                                                                                                    Log.w("ConstraintSet", sbA0k.toString());
                                                                                                    break;
                                                                                                default:
                                                                                                    sbA0k = AnonymousClass001.A0k();
                                                                                                    str = "Unknown attribute 0x";
                                                                                                    sbA0k.append(str);
                                                                                                    C18N.A1Q(sbA0k, index);
                                                                                                    sbA0k.append("   ");
                                                                                                    sbA0k.append(sparseIntArray.get(index));
                                                                                                    Log.w("ConstraintSet", sbA0k.toString());
                                                                                                    break;
                                                                                            }
                                                                                    }
                                                                            }
                                                                        }
                                                                        typedArrayObtainStyledAttributes.recycle();
                                                                        break;
                                                                    } else {
                                                                        runtimeExceptionA0H = AbstractC76803hP.A0H(xml);
                                                                        throw runtimeExceptionA0H;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                            case -1984451626:
                                                                if (name2.equals("Motion")) {
                                                                    if (c91204NoA03 != null) {
                                                                        C4Nn c4Nn = c91204NoA03.A04;
                                                                        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(Xml.asAttributeSet(xml), AbstractC84433wA.A05);
                                                                        c4Nn.A0C = true;
                                                                        int indexCount2 = typedArrayObtainStyledAttributes2.getIndexCount();
                                                                        for (int i5 = 0; i5 < indexCount2; i5++) {
                                                                            int index2 = typedArrayObtainStyledAttributes2.getIndex(i5);
                                                                            switch (C4Nn.A0D.get(index2)) {
                                                                                case 1:
                                                                                    c4Nn.A01 = typedArrayObtainStyledAttributes2.getFloat(index2, c4Nn.A01);
                                                                                    break;
                                                                                case 2:
                                                                                    c4Nn.A06 = typedArrayObtainStyledAttributes2.getInt(index2, c4Nn.A06);
                                                                                    break;
                                                                                case 3:
                                                                                    c4Nn.A0B = typedArrayObtainStyledAttributes2.peekValue(index2).type == 3 ? typedArrayObtainStyledAttributes2.getString(index2) : AbstractC92264Ta.A00[typedArrayObtainStyledAttributes2.getInteger(index2, 0)];
                                                                                    break;
                                                                                case 4:
                                                                                    c4Nn.A05 = typedArrayObtainStyledAttributes2.getInt(index2, 0);
                                                                                    break;
                                                                                case 5:
                                                                                    c4Nn.A04 = C4Np.A00(typedArrayObtainStyledAttributes2, index2, c4Nn.A04);
                                                                                    break;
                                                                                case 6:
                                                                                    c4Nn.A03 = typedArrayObtainStyledAttributes2.getInteger(index2, c4Nn.A03);
                                                                                    break;
                                                                                case 7:
                                                                                    c4Nn.A00 = typedArrayObtainStyledAttributes2.getFloat(index2, c4Nn.A00);
                                                                                    break;
                                                                                case 8:
                                                                                    c4Nn.A09 = typedArrayObtainStyledAttributes2.getInteger(index2, c4Nn.A09);
                                                                                    break;
                                                                                case 9:
                                                                                    c4Nn.A02 = typedArrayObtainStyledAttributes2.getFloat(index2, c4Nn.A02);
                                                                                    break;
                                                                                case 10:
                                                                                    TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes2.peekValue(index2);
                                                                                    if (typedValuePeekValue.type == 1) {
                                                                                        c4Nn.A08 = typedArrayObtainStyledAttributes2.getResourceId(index2, -1);
                                                                                        break;
                                                                                    } else if (typedValuePeekValue.type != 3) {
                                                                                        typedArrayObtainStyledAttributes2.getInteger(index2, c4Nn.A08);
                                                                                        break;
                                                                                    } else {
                                                                                        String string = typedArrayObtainStyledAttributes2.getString(index2);
                                                                                        c4Nn.A0A = string;
                                                                                        if (string.indexOf("/") <= 0) {
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                            }
                                                                        }
                                                                        typedArrayObtainStyledAttributes2.recycle();
                                                                        break;
                                                                    } else {
                                                                        runtimeExceptionA0H = AbstractC76803hP.A0H(xml);
                                                                        throw runtimeExceptionA0H;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                break;
                                                            case -1962203927:
                                                                if (name2.equals("ConstraintOverride")) {
                                                                    c91204NoA03 = C4Np.A03(context, Xml.asAttributeSet(xml), true);
                                                                    break;
                                                                } else {
                                                                    break;
                                                                }
                                                            case -1269513683:
                                                                if (name2.equals("PropertySet")) {
                                                                    if (c91204NoA03 != null) {
                                                                        C91174Nk c91174Nk = c91204NoA03.A05;
                                                                        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(Xml.asAttributeSet(xml), AbstractC84433wA.A06);
                                                                        c91174Nk.A04 = true;
                                                                        int indexCount3 = typedArrayObtainStyledAttributes3.getIndexCount();
                                                                        for (int i6 = 0; i6 < indexCount3; i6++) {
                                                                            int index3 = typedArrayObtainStyledAttributes3.getIndex(i6);
                                                                            if (index3 == 1) {
                                                                                c91174Nk.A00 = typedArrayObtainStyledAttributes3.getFloat(index3, c91174Nk.A00);
                                                                            } else if (index3 == 0) {
                                                                                int i7 = typedArrayObtainStyledAttributes3.getInt(index3, c91174Nk.A03);
                                                                                c91174Nk.A03 = i7;
                                                                                c91174Nk.A03 = C4Np.A04[i7];
                                                                            } else if (index3 == 4) {
                                                                                c91174Nk.A02 = typedArrayObtainStyledAttributes3.getInt(index3, c91174Nk.A02);
                                                                            } else if (index3 == 3) {
                                                                                c91174Nk.A01 = typedArrayObtainStyledAttributes3.getFloat(index3, c91174Nk.A01);
                                                                            }
                                                                        }
                                                                        typedArrayObtainStyledAttributes3.recycle();
                                                                        break;
                                                                    } else {
                                                                        runtimeExceptionA0H = AbstractC76803hP.A0H(xml);
                                                                        throw runtimeExceptionA0H;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                            case -1238332596:
                                                                if (name2.equals("Transform")) {
                                                                    if (c91204NoA03 != null) {
                                                                        C91184Nl c91184Nl = c91204NoA03.A06;
                                                                        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(Xml.asAttributeSet(xml), AbstractC84433wA.A08);
                                                                        c91184Nl.A0D = true;
                                                                        int indexCount4 = typedArrayObtainStyledAttributes4.getIndexCount();
                                                                        for (int i8 = 0; i8 < indexCount4; i8++) {
                                                                            int index4 = typedArrayObtainStyledAttributes4.getIndex(i8);
                                                                            switch (C91184Nl.A0E.get(index4)) {
                                                                                case 1:
                                                                                    c91184Nl.A01 = typedArrayObtainStyledAttributes4.getFloat(index4, c91184Nl.A01);
                                                                                    break;
                                                                                case 2:
                                                                                    c91184Nl.A02 = typedArrayObtainStyledAttributes4.getFloat(index4, c91184Nl.A02);
                                                                                    break;
                                                                                case 3:
                                                                                    c91184Nl.A03 = typedArrayObtainStyledAttributes4.getFloat(index4, c91184Nl.A03);
                                                                                    break;
                                                                                case 4:
                                                                                    c91184Nl.A04 = typedArrayObtainStyledAttributes4.getFloat(index4, c91184Nl.A04);
                                                                                    break;
                                                                                case 5:
                                                                                    c91184Nl.A05 = typedArrayObtainStyledAttributes4.getFloat(index4, c91184Nl.A05);
                                                                                    break;
                                                                                case 6:
                                                                                    c91184Nl.A06 = typedArrayObtainStyledAttributes4.getDimension(index4, c91184Nl.A06);
                                                                                    break;
                                                                                case 7:
                                                                                    c91184Nl.A07 = typedArrayObtainStyledAttributes4.getDimension(index4, c91184Nl.A07);
                                                                                    break;
                                                                                case 8:
                                                                                    c91184Nl.A08 = typedArrayObtainStyledAttributes4.getDimension(index4, c91184Nl.A08);
                                                                                    break;
                                                                                case 9:
                                                                                    c91184Nl.A09 = typedArrayObtainStyledAttributes4.getDimension(index4, c91184Nl.A09);
                                                                                    break;
                                                                                case 10:
                                                                                    c91184Nl.A0A = typedArrayObtainStyledAttributes4.getDimension(index4, c91184Nl.A0A);
                                                                                    break;
                                                                                case 11:
                                                                                    c91184Nl.A0C = true;
                                                                                    c91184Nl.A00 = typedArrayObtainStyledAttributes4.getDimension(index4, c91184Nl.A00);
                                                                                    break;
                                                                                case 12:
                                                                                    c91184Nl.A0B = C4Np.A00(typedArrayObtainStyledAttributes4, index4, c91184Nl.A0B);
                                                                                    break;
                                                                            }
                                                                        }
                                                                        typedArrayObtainStyledAttributes4.recycle();
                                                                        break;
                                                                    } else {
                                                                        runtimeExceptionA0H = AbstractC76803hP.A0H(xml);
                                                                        throw runtimeExceptionA0H;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                            case -71750448:
                                                                if (name2.equals("Guideline")) {
                                                                    c91204NoA03 = C4Np.A03(context, Xml.asAttributeSet(xml), false);
                                                                    C91194Nm c91194Nm2 = c91204NoA03.A03;
                                                                    c91194Nm2.A14 = true;
                                                                    c91194Nm2.A12 = true;
                                                                    break;
                                                                } else {
                                                                    break;
                                                                }
                                                            case 366511058:
                                                                if (name2.equals("CustomMethod")) {
                                                                    if (c91204NoA03 == null) {
                                                                        HashMap map = c91204NoA03.A02;
                                                                        TypedArray typedArrayObtainStyledAttributes5 = context.obtainStyledAttributes(Xml.asAttributeSet(xml), AbstractC84433wA.A03);
                                                                        int indexCount5 = typedArrayObtainStyledAttributes5.getIndexCount();
                                                                        String string2 = null;
                                                                        Object objValueOf = null;
                                                                        Integer num = null;
                                                                        boolean z = false;
                                                                        for (int i9 = 0; i9 < indexCount5; i9++) {
                                                                            int index5 = typedArrayObtainStyledAttributes5.getIndex(i9);
                                                                            if (index5 == 0) {
                                                                                string2 = typedArrayObtainStyledAttributes5.getString(index5);
                                                                                if (string2 != null && string2.length() > 0) {
                                                                                    string2 = AbstractC10760Rg.A0N(string2.substring(1), Character.toUpperCase(string2.charAt(0)));
                                                                                }
                                                                            } else if (index5 == 10) {
                                                                                string2 = typedArrayObtainStyledAttributes5.getString(index5);
                                                                                z = true;
                                                                            } else if (index5 == 1) {
                                                                                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes5.getBoolean(index5, false));
                                                                                num = C0RG.A0j;
                                                                            } else if (index5 == 3) {
                                                                                num = C0RG.A0C;
                                                                                objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes5.getColor(index5, 0));
                                                                            } else if (index5 == 2) {
                                                                                num = C0RG.A0N;
                                                                                objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes5.getColor(index5, 0));
                                                                            } else if (index5 == 7) {
                                                                                num = C0RG.A0u;
                                                                                objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes5.getDimension(index5, 0.0f), context.getResources().getDisplayMetrics()));
                                                                            } else if (index5 == 4) {
                                                                                num = C0RG.A0u;
                                                                                objValueOf = Float.valueOf(typedArrayObtainStyledAttributes5.getDimension(index5, 0.0f));
                                                                            } else if (index5 == 5) {
                                                                                num = C0RG.A01;
                                                                                objValueOf = Float.valueOf(typedArrayObtainStyledAttributes5.getFloat(index5, Float.NaN));
                                                                            } else if (index5 == 6) {
                                                                                num = C0RG.A00;
                                                                                objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes5.getInteger(index5, -1));
                                                                            } else if (index5 == 9) {
                                                                                num = C0RG.A0Y;
                                                                                objValueOf = typedArrayObtainStyledAttributes5.getString(index5);
                                                                            } else if (index5 == 8) {
                                                                                num = C0RG.A15;
                                                                                int resourceId = typedArrayObtainStyledAttributes5.getResourceId(index5, -1);
                                                                                if (resourceId == -1) {
                                                                                    resourceId = typedArrayObtainStyledAttributes5.getInt(index5, -1);
                                                                                }
                                                                                objValueOf = Integer.valueOf(resourceId);
                                                                            }
                                                                        }
                                                                        if (string2 != null && objValueOf != null) {
                                                                            C4UM c4um = new C4UM();
                                                                            c4um.A04 = string2;
                                                                            c4um.A03 = num;
                                                                            c4um.A07 = z;
                                                                            C4UM.A00(c4um, objValueOf);
                                                                            map.put(string2, c4um);
                                                                        }
                                                                        typedArrayObtainStyledAttributes5.recycle();
                                                                        break;
                                                                    } else {
                                                                        runtimeExceptionA0H = AbstractC76803hP.A0H(xml);
                                                                        throw runtimeExceptionA0H;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                break;
                                                            case 1331510167:
                                                                if (name2.equals("Barrier")) {
                                                                    c91204NoA03 = C4Np.A03(context, Xml.asAttributeSet(xml), false);
                                                                    c91204NoA03.A03.A0f = 1;
                                                                    break;
                                                                } else {
                                                                    break;
                                                                }
                                                            case 1791837707:
                                                                if (!name2.equals("CustomAttribute")) {
                                                                    continue;
                                                                } else if (c91204NoA03 == null) {
                                                                }
                                                                break;
                                                            case 1803088381:
                                                                if (name2.equals("Constraint")) {
                                                                    c91204NoA03 = C4Np.A03(context, Xml.asAttributeSet(xml), false);
                                                                    break;
                                                                } else {
                                                                    break;
                                                                }
                                                        }
                                                    } else if (eventType == 3) {
                                                        String lowerCase = xml.getName().toLowerCase(Locale.ROOT);
                                                        switch (lowerCase.hashCode()) {
                                                            case -2075718416:
                                                                if (lowerCase.equals("guideline")) {
                                                                    c4Np.A00.put(Integer.valueOf(c91204NoA03.A00), c91204NoA03);
                                                                    c91204NoA03 = null;
                                                                    break;
                                                                } else {
                                                                    break;
                                                                }
                                                            case -190376483:
                                                                if (lowerCase.equals("constraint")) {
                                                                    c4Np.A00.put(Integer.valueOf(c91204NoA03.A00), c91204NoA03);
                                                                    c91204NoA03 = null;
                                                                    break;
                                                                } else {
                                                                    break;
                                                                }
                                                            case 426575017:
                                                                if (lowerCase.equals("constraintoverride")) {
                                                                    c4Np.A00.put(Integer.valueOf(c91204NoA03.A00), c91204NoA03);
                                                                    c91204NoA03 = null;
                                                                    break;
                                                                } else {
                                                                    break;
                                                                }
                                                            case 2146106725:
                                                                if (lowerCase.equals("constraintset")) {
                                                                    c92104Si.A00.put(identifier, c4Np);
                                                                    break;
                                                                } else {
                                                                    break;
                                                                }
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                                c92104Si.A00.put(identifier, c4Np);
                                            } else {
                                                identifier = -1;
                                            }
                                            if (attributeValue.length() > 1) {
                                                identifier = Integer.parseInt(attributeValue.substring(1));
                                            } else {
                                                Log.e("ConstraintLayoutStates", "error in parsing id");
                                            }
                                            C91204No c91204NoA032 = null;
                                            while (eventType != 1) {
                                            }
                                            c92104Si.A00.put(identifier, c4Np);
                                        }
                                    }
                                }
                            } else {
                                continue;
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                c92204St = new C92204St();
                                c92204St.A03 = AnonymousClass001.A0t();
                                c92204St.A00 = -1;
                                TypedArray typedArrayObtainStyledAttributes6 = context.obtainStyledAttributes(Xml.asAttributeSet(xml), AbstractC84433wA.A07);
                                int indexCount6 = typedArrayObtainStyledAttributes6.getIndexCount();
                                for (int i10 = 0; i10 < indexCount6; i10++) {
                                    int index6 = typedArrayObtainStyledAttributes6.getIndex(i10);
                                    if (index6 == 0) {
                                        c92204St.A01 = typedArrayObtainStyledAttributes6.getResourceId(index6, c92204St.A01);
                                    } else if (index6 == 1) {
                                        c92204St.A00 = typedArrayObtainStyledAttributes6.getResourceId(index6, c92204St.A00);
                                        String resourceTypeName = context.getResources().getResourceTypeName(c92204St.A00);
                                        context.getResources().getResourceName(c92204St.A00);
                                        if ("layout".equals(resourceTypeName)) {
                                            C4Np c4Np2 = new C4Np();
                                            c92204St.A02 = c4Np2;
                                            c4Np2.A0A((ConstraintLayout) LayoutInflater.from(context).inflate(c92204St.A00, (ViewGroup) null));
                                        }
                                    }
                                }
                                typedArrayObtainStyledAttributes6.recycle();
                                c92104Si.A01.put(c92204St.A01, c92204St);
                                break;
                            } else {
                                break;
                            }
                        case 1901439077:
                            if (name.equals("Variant")) {
                                C92244Sy c92244Sy = new C92244Sy();
                                c92244Sy.A03 = Float.NaN;
                                c92244Sy.A02 = Float.NaN;
                                c92244Sy.A01 = Float.NaN;
                                c92244Sy.A00 = Float.NaN;
                                c92244Sy.A04 = -1;
                                TypedArray typedArrayObtainStyledAttributes7 = context.obtainStyledAttributes(Xml.asAttributeSet(xml), AbstractC84433wA.A09);
                                int indexCount7 = typedArrayObtainStyledAttributes7.getIndexCount();
                                for (int i11 = 0; i11 < indexCount7; i11++) {
                                    int index7 = typedArrayObtainStyledAttributes7.getIndex(i11);
                                    if (index7 == 0) {
                                        c92244Sy.A04 = typedArrayObtainStyledAttributes7.getResourceId(index7, c92244Sy.A04);
                                        String resourceTypeName2 = context.getResources().getResourceTypeName(c92244Sy.A04);
                                        context.getResources().getResourceName(c92244Sy.A04);
                                        if ("layout".equals(resourceTypeName2)) {
                                            C4Np c4Np3 = new C4Np();
                                            c92244Sy.A05 = c4Np3;
                                            c4Np3.A0A((ConstraintLayout) LayoutInflater.from(context).inflate(c92244Sy.A04, (ViewGroup) null));
                                        }
                                    } else if (index7 == 1) {
                                        c92244Sy.A00 = typedArrayObtainStyledAttributes7.getDimension(index7, c92244Sy.A00);
                                    } else if (index7 == 2) {
                                        c92244Sy.A02 = typedArrayObtainStyledAttributes7.getDimension(index7, c92244Sy.A02);
                                    } else if (index7 == 3) {
                                        c92244Sy.A01 = typedArrayObtainStyledAttributes7.getDimension(index7, c92244Sy.A01);
                                    } else if (index7 == 4) {
                                        c92244Sy.A03 = typedArrayObtainStyledAttributes7.getDimension(index7, c92244Sy.A03);
                                    }
                                }
                                typedArrayObtainStyledAttributes7.recycle();
                                if (c92204St != null) {
                                    c92204St.A03.add(c92244Sy);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                    }
                }
            }
        } catch (IOException | XmlPullParserException e) {
            Log.e("ConstraintLayoutStates", AbstractC10760Rg.A0V("Error parsing resource: ", i), e);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = c92104Si;
    }

    private void A01(AttributeSet attributeSet, int i, int i2) throws XmlPullParserException, Resources.NotFoundException, NumberFormatException, IOException {
        C84273vu c84273vu = this.A08;
        c84273vu.A0m = this;
        C84423w9 c84423w9 = this.A09;
        c84273vu.A08 = c84423w9;
        c84273vu.A0A.A03 = c84423w9;
        this.A06.put(getId(), this);
        this.A0B = null;
        if (attributeSet != null) {
            Context context = getContext();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC84433wA.A01, i, i2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 16) {
                    this.A04 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.A04);
                } else if (index == 17) {
                    this.A03 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.A03);
                } else if (index == 14) {
                    this.A02 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.A02);
                } else if (index == 15) {
                    this.A01 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.A01);
                } else if (index == 113) {
                    this.A05 = typedArrayObtainStyledAttributes.getInt(index, this.A05);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            A00(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.A0A = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        C4Np c4Np = new C4Np();
                        this.A0B = c4Np;
                        XmlResourceParser xml = context.getResources().getXml(resourceId2);
                        try {
                            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                                if (eventType == 2) {
                                    String name = xml.getName();
                                    C91204No c91204NoA03 = C4Np.A03(context, Xml.asAttributeSet(xml), false);
                                    if (name.equalsIgnoreCase("Guideline")) {
                                        c91204NoA03.A03.A14 = true;
                                    }
                                    c4Np.A00.put(Integer.valueOf(c91204NoA03.A00), c91204NoA03);
                                }
                            }
                        } catch (IOException | XmlPullParserException e) {
                            Log.e("ConstraintSet", AbstractC10760Rg.A0V("Error parsing resource: ", resourceId2), e);
                        }
                    } catch (Resources.NotFoundException unused2) {
                        this.A0B = null;
                    }
                    this.A00 = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        int i4 = this.A05;
        c84273vu.A01 = i4;
        C84333w0.A0H = (i4 & 512) == 512;
    }

    /* JADX WARN: Removed duplicated region for block: B:394:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0175 A[PHI: r14
      0x0175: PHI (r14v2 java.lang.Integer) = (r14v1 java.lang.Integer), (r14v25 java.lang.Integer) binds: [B:440:0x0173, B:436:0x016b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0189 A[PHI: r15
      0x0189: PHI (r15v2 java.lang.Integer) = (r15v1 java.lang.Integer), (r15v35 java.lang.Integer) binds: [B:447:0x0187, B:443:0x017f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:512:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x03ba A[PHI: r14
      0x03ba: PHI (r14v19 boolean) = (r14v18 boolean), (r14v22 boolean), (r14v22 boolean), (r14v23 boolean) binds: [B:550:0x03ab, B:552:0x03af, B:555:0x03b7, B:556:0x03b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:562:0x03c6 A[PHI: r14
      0x03c6: PHI (r14v20 boolean) = (r14v19 boolean), (r14v21 boolean) binds: [B:558:0x03bc, B:560:0x03c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:564:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:697:0x037d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(C84273vu c84273vu, ConstraintLayout constraintLayout, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        boolean z;
        boolean z2;
        boolean z3;
        C4OL c4ol;
        C4OJ c4oj;
        int i12;
        boolean zA0X;
        boolean z4;
        int i13 = i10 - i11;
        int i14 = i7 - i6;
        int iMax = i13;
        int iMax2 = i14;
        C84423w9 c84423w9 = constraintLayout.A09;
        int i15 = c84423w9.A03;
        int i16 = c84423w9.A05;
        Integer num = C0RG.A00;
        Integer num2 = num;
        int childCount = constraintLayout.getChildCount();
        if (i4 != Integer.MIN_VALUE) {
            if (i4 == 0) {
                num = C0RG.A01;
                if (childCount == 0) {
                    iMax = Math.max(0, constraintLayout.A04);
                }
            } else if (i4 == 1073741824) {
                iMax = Math.min(constraintLayout.A02 - i16, i13);
            }
            iMax = 0;
        } else {
            num = C0RG.A01;
            if (childCount == 0) {
            }
        }
        if (i3 != Integer.MIN_VALUE) {
            if (i3 == 0) {
                num2 = C0RG.A01;
                if (childCount == 0) {
                    iMax2 = Math.max(0, constraintLayout.A03);
                }
            } else if (i3 == 1073741824) {
                iMax2 = Math.min(constraintLayout.A01 - i15, i14);
            }
            iMax2 = 0;
        } else {
            num2 = C0RG.A01;
            if (childCount == 0) {
            }
        }
        if (iMax != c84273vu.A07() || iMax2 != c84273vu.A06()) {
            c84273vu.A0A.A08 = true;
        }
        c84273vu.A0V = 0;
        c84273vu.A0W = 0;
        int i17 = constraintLayout.A02 - i16;
        int[] iArr = c84273vu.A0w;
        iArr[0] = i17;
        iArr[1] = constraintLayout.A01 - i15;
        c84273vu.A0N = 0;
        c84273vu.A0M = 0;
        Integer[] numArr = c84273vu.A11;
        numArr[0] = num;
        c84273vu.A0F(iMax);
        numArr[1] = num2;
        c84273vu.A0E(iMax2);
        int i18 = constraintLayout.A04 - i16;
        if (i18 < 0) {
            i18 = 0;
        }
        c84273vu.A0N = i18;
        int i19 = constraintLayout.A03 - i15;
        if (i19 < 0) {
            i19 = 0;
        }
        c84273vu.A0M = i19;
        c84273vu.A02 = i9;
        c84273vu.A03 = i8;
        C84303vx c84303vx = c84273vu.A09;
        InterfaceC93214Yh interfaceC93214Yh = c84273vu.A08;
        ArrayList arrayList = ((AbstractC91034Mu) c84273vu).A00;
        int size = arrayList.size();
        int iA07 = c84273vu.A07();
        int iA06 = c84273vu.A06();
        boolean z5 = (i5 & 128) == 128;
        if (!z5 && (i5 & 64) != 64) {
            z = false;
            break;
        }
        z = true;
        int i20 = 0;
        while (i20 < size) {
            C91044Mv c91044Mv = (C91044Mv) arrayList.get(i20);
            Integer num3 = c91044Mv.A11[0];
            Integer num4 = C0RG.A0C;
            boolean zA1W = C18O.A1W(num3, num4);
            boolean zA1W2 = C18O.A1W(c91044Mv.A11[1], num4);
            if (!zA1W || !zA1W2) {
                z2 = false;
                if ((!c91044Mv.A0Q() && z2) || ((c91044Mv.A0R() && z2) || c91044Mv.A0Q() || c91044Mv.A0R())) {
                    z = false;
                    break;
                }
            } else {
                z2 = true;
                if (c91044Mv.A01 <= 0.0f) {
                }
                i20 = !c91044Mv.A0Q() ? i20 + 1 : i20 + 1;
            }
        }
        if (i4 != 1073741824 || i3 != 1073741824) {
            z3 = z5;
        }
        boolean z6 = z & z3;
        if (z6) {
            int iMin = Math.min(iArr[0], i13);
            int iMin2 = Math.min(iArr[1], i14);
            if (i4 == 1073741824 && iA07 != iMin) {
                c84273vu.A0F(iMin);
                c84273vu.A0A.A07 = true;
            }
            if (i3 == 1073741824 && iA06 != iMin2) {
                c84273vu.A0E(iMin2);
                c84273vu.A0A.A07 = true;
            }
            if (i4 == 1073741824 && i3 == 1073741824) {
                C84323vz c84323vz = c84273vu.A0A;
                zA0X = true;
                boolean z7 = z5 & true;
                if (c84323vz.A07 || c84323vz.A08) {
                    C84273vu c84273vu2 = c84323vz.A01;
                    Iterator it = ((AbstractC91034Mu) c84273vu2).A00.iterator();
                    while (it.hasNext()) {
                        C91044Mv c91044Mv2 = (C91044Mv) it.next();
                        c91044Mv2.A0B();
                        c91044Mv2.A0u = false;
                        c91044Mv2.A0k.A0H();
                        c91044Mv2.A0l.A0H();
                    }
                    c84273vu2.A0B();
                    c84273vu2.A0u = false;
                    c84273vu2.A0k.A0H();
                    c84273vu2.A0l.A0H();
                    c84323vz.A08 = false;
                }
                C84323vz.A02(c84323vz.A00, c84323vz);
                C84273vu c84273vu3 = c84323vz.A01;
                c84273vu3.A0V = 0;
                c84273vu3.A0W = 0;
                Integer[] numArr2 = c84273vu3.A11;
                Integer num5 = numArr2[0];
                Integer num6 = numArr2[1];
                if (c84323vz.A07) {
                    C84323vz.A03(c84323vz);
                }
                int iA08 = c84273vu3.A08();
                int iA09 = c84273vu3.A09();
                c84273vu3.A0k.A04.A02(iA08);
                c84273vu3.A0l.A04.A02(iA09);
                C84323vz.A04(c84323vz);
                Integer num7 = C0RG.A01;
                if ((num5 == num7 || num6 == num7) && z7) {
                    Iterator it2 = c84323vz.A06.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!((AbstractC92694Vo) it2.next()).A0G()) {
                                break;
                            }
                        } else {
                            if (num5 == num7) {
                                c84273vu3.A11[0] = num;
                                c84273vu3.A0F(C84323vz.A00(c84273vu3, c84323vz, 0));
                                c84273vu3.A0k.A05.A02(c84273vu3.A07());
                            }
                            if (num6 == num7) {
                                c84273vu3.A11[1] = num;
                                c84273vu3.A0E(C84323vz.A00(c84273vu3, c84323vz, 1));
                                c84273vu3.A0l.A05.A02(c84273vu3.A06());
                            }
                        }
                    }
                }
                Integer[] numArr3 = c84273vu3.A11;
                Integer num8 = numArr3[0];
                if (num8 == num || num8 == C0RG.A0N) {
                    int iA072 = c84273vu3.A07() + iA08;
                    c84273vu3.A0k.A03.A02(iA072);
                    c84273vu3.A0k.A05.A02(iA072 - iA08);
                    C84323vz.A04(c84323vz);
                    Integer num9 = numArr3[1];
                    if (num9 == num || num9 == C0RG.A0N) {
                        int iA062 = c84273vu3.A06() + iA09;
                        c84273vu3.A0l.A03.A02(iA062);
                        c84273vu3.A0l.A05.A02(iA062 - iA09);
                    }
                    C84323vz.A04(c84323vz);
                    z4 = true;
                } else {
                    z4 = false;
                }
                ArrayList arrayList2 = c84323vz.A06;
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    AbstractC92694Vo abstractC92694Vo = (AbstractC92694Vo) it3.next();
                    if (abstractC92694Vo.A02 != c84273vu3 || abstractC92694Vo.A09) {
                        abstractC92694Vo.A0C();
                    }
                }
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    AbstractC92694Vo abstractC92694Vo2 = (AbstractC92694Vo) it4.next();
                    if (z4 || abstractC92694Vo2.A02 != c84273vu3) {
                        if (!abstractC92694Vo2.A04.A0B || ((!abstractC92694Vo2.A03.A0B && !(abstractC92694Vo2 instanceof C4OH)) || (!abstractC92694Vo2.A05.A0B && !(abstractC92694Vo2 instanceof C4OK) && !(abstractC92694Vo2 instanceof C4OH)))) {
                            zA0X = false;
                            break;
                        }
                    }
                }
                numArr3[0] = num5;
                numArr3[1] = num6;
                i12 = 2;
            } else {
                C84323vz c84323vz2 = c84273vu.A0A;
                if (c84323vz2.A07) {
                    C84273vu c84273vu4 = c84323vz2.A01;
                    Iterator it5 = ((AbstractC91034Mu) c84273vu4).A00.iterator();
                    while (it5.hasNext()) {
                        C91044Mv c91044Mv3 = (C91044Mv) it5.next();
                        c91044Mv3.A0B();
                        c91044Mv3.A0u = false;
                        C4OL c4ol2 = c91044Mv3.A0k;
                        c4ol2.A05.A0B = false;
                        c4ol2.A09 = false;
                        c4ol2.A0H();
                        C4OJ c4oj2 = c91044Mv3.A0l;
                        c4oj2.A05.A0B = false;
                        c4oj2.A09 = false;
                        c4oj2.A0H();
                    }
                    c84273vu4.A0B();
                    c84273vu4.A0u = false;
                    C4OL c4ol3 = c84273vu4.A0k;
                    c4ol3.A05.A0B = false;
                    c4ol3.A09 = false;
                    c4ol3.A0H();
                    C4OJ c4oj3 = c84273vu4.A0l;
                    c4oj3.A05.A0B = false;
                    c4oj3.A09 = false;
                    c4oj3.A0H();
                    C84323vz.A03(c84323vz2);
                }
                C84323vz.A02(c84323vz2.A00, c84323vz2);
                C84273vu c84273vu5 = c84323vz2.A01;
                c84273vu5.A0V = 0;
                c84273vu5.A0W = 0;
                c84273vu5.A0k.A04.A02(0);
                c84273vu5.A0l.A04.A02(0);
                boolean zA0X2 = true;
                if (i4 == 1073741824) {
                    zA0X2 = c84273vu.A0X(0, z5) & true;
                    i12 = 1;
                } else {
                    i12 = 0;
                }
                if (i3 == 1073741824) {
                    zA0X = c84273vu.A0X(1, z5) & zA0X2;
                    i12++;
                } else {
                    zA0X = zA0X2;
                }
            }
            if (zA0X) {
                c84273vu.A0O(AnonymousClass001.A1P(i4, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), AnonymousClass001.A1P(i3, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                if (i12 != 2) {
                    int i21 = c84273vu.A01;
                    if (size > 0) {
                        int size2 = ((AbstractC91034Mu) c84273vu).A00.size();
                        boolean z8 = (c84273vu.A01 & 64) == 64;
                        InterfaceC93214Yh interfaceC93214Yh2 = c84273vu.A08;
                        for (int i22 = 0; i22 < size2; i22++) {
                            C91044Mv c91044Mv4 = (C91044Mv) ((AbstractC91034Mu) c84273vu).A00.get(i22);
                            if (!(c91044Mv4 instanceof C125625vi) && !(c91044Mv4 instanceof C125635vj) && (!z8 || (c4ol = c91044Mv4.A0k) == null || (c4oj = c91044Mv4.A0l) == null || !c4ol.A05.A0B || !c4oj.A05.A0B)) {
                                Integer[] numArr4 = c91044Mv4.A11;
                                Integer num10 = numArr4[0];
                                Integer num11 = numArr4[1];
                                Integer num12 = C0RG.A0C;
                                if (num10 != num12 || c91044Mv4.A0H == 1 || num11 != num12 || c91044Mv4.A0G == 1) {
                                    boolean z9 = false;
                                    if ((c84273vu.A01 & 1) != 1) {
                                        C84303vx.A00(c91044Mv4, interfaceC93214Yh2, c84303vx, 0);
                                    } else if (num10 == num12 && c91044Mv4.A0H == 0) {
                                        if (num11 != num12) {
                                            if (!c91044Mv4.A0Q()) {
                                                z9 = true;
                                            }
                                            if (num11 != num12) {
                                            }
                                        }
                                        if (c91044Mv4.A0G == 0) {
                                        }
                                    } else if (num11 != num12) {
                                        if (c91044Mv4.A0G == 0) {
                                            if (num10 != num12) {
                                                if (!c91044Mv4.A0Q()) {
                                                    z9 = true;
                                                }
                                                if (num10 != num12) {
                                                }
                                            }
                                            if (c91044Mv4.A01 > 0.0f) {
                                            }
                                        } else if (num10 != num12 || num11 == num12) {
                                            if (c91044Mv4.A01 > 0.0f) {
                                                if (z9) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        ConstraintLayout constraintLayout2 = ((C84423w9) interfaceC93214Yh2).A06;
                        int childCount2 = constraintLayout2.getChildCount();
                        int i23 = 0;
                        for (int i24 = 0; i24 < childCount2; i24++) {
                            constraintLayout2.getChildAt(i24);
                        }
                        ArrayList arrayList3 = constraintLayout2.A0C;
                        int size3 = arrayList3.size();
                        if (size3 > 0) {
                            do {
                                arrayList3.get(i23);
                                i23++;
                            } while (i23 < size3);
                        }
                    }
                    c84303vx.A01(c84273vu);
                    ArrayList arrayList4 = c84303vx.A02;
                    int size4 = arrayList4.size();
                    if (size > 0) {
                        int i25 = c84273vu.A0N;
                        int i26 = c84273vu.A0M;
                        c84273vu.A0N = 0;
                        c84273vu.A0M = 0;
                        c84273vu.A0F(iA07);
                        c84273vu.A0E(iA06);
                        if (i25 < 0) {
                            i25 = 0;
                        }
                        c84273vu.A0N = i25;
                        if (i26 < 0) {
                            i26 = 0;
                        }
                        c84273vu.A0M = i26;
                        C84273vu c84273vu6 = c84303vx.A00;
                        c84273vu6.A04 = 0;
                        c84273vu6.A0W();
                    }
                    if (size4 > 0) {
                        Integer num13 = numArr[0];
                        Integer num14 = C0RG.A01;
                        boolean z10 = num13 == num14;
                        boolean z11 = numArr[1] == num14;
                        int iA073 = c84273vu.A07();
                        C84273vu c84273vu7 = c84303vx.A00;
                        int iMax3 = Math.max(iA073, c84273vu7.A0N);
                        int iMax4 = Math.max(c84273vu.A06(), c84273vu7.A0M);
                        int i27 = 0;
                        boolean z12 = false;
                        do {
                            arrayList4.get(i27);
                            i27++;
                        } while (i27 < size4);
                        int i28 = 0;
                        do {
                            int i29 = 0;
                            do {
                                C91044Mv c91044Mv5 = (C91044Mv) arrayList4.get(i29);
                                if (!(c91044Mv5 instanceof InterfaceC93144Ya) && !(c91044Mv5 instanceof C125625vi) && c91044Mv5.A0R != 8 && (!z6 || !c91044Mv5.A0k.A05.A0B || !c91044Mv5.A0l.A05.A0B)) {
                                    int iA074 = c91044Mv5.A07();
                                    int iA063 = c91044Mv5.A06();
                                    int i30 = c91044Mv5.A08;
                                    boolean zA00 = z12 | C84303vx.A00(c91044Mv5, interfaceC93214Yh, c84303vx, i28 == 1 ? 2 : 1);
                                    int iA075 = c91044Mv5.A07();
                                    int iA064 = c91044Mv5.A06();
                                    if (iA075 != iA074) {
                                        c91044Mv5.A0F(iA075);
                                        if (z10 && c91044Mv5.A08() + c91044Mv5.A0S > iMax3) {
                                            iMax3 = Math.max(iMax3, c91044Mv5.A08() + c91044Mv5.A0S + c91044Mv5.A0A(C0RG.A0N).A02());
                                        }
                                        zA00 = true;
                                    }
                                    if (iA064 != iA063) {
                                        c91044Mv5.A0E(iA064);
                                        if (z11 && c91044Mv5.A09() + c91044Mv5.A0A > iMax4) {
                                            iMax4 = Math.max(iMax4, c91044Mv5.A09() + c91044Mv5.A0A + c91044Mv5.A0A(C0RG.A0Y).A02());
                                        }
                                        zA00 = true;
                                    }
                                    if (c91044Mv5.A0p) {
                                        z12 = true;
                                        if (i30 == c91044Mv5.A08) {
                                            z12 = zA00;
                                        }
                                    }
                                }
                                i29++;
                            } while (i29 < size4);
                            if (!z12) {
                                break;
                            }
                            i28++;
                            int i31 = c84273vu.A0N;
                            int i32 = c84273vu.A0M;
                            c84273vu.A0N = 0;
                            c84273vu.A0M = 0;
                            c84273vu.A0F(iA07);
                            c84273vu.A0E(iA06);
                            if (i31 < 0) {
                                i31 = 0;
                            }
                            c84273vu.A0N = i31;
                            if (i32 < 0) {
                                i32 = 0;
                            }
                            c84273vu.A0M = i32;
                            c84273vu7.A04 = i28;
                            c84273vu7.A0W();
                            z12 = false;
                        } while (i28 < 2);
                    }
                    c84273vu.A01 = i21;
                    C84333w0.A0H = (i21 & 512) == 512;
                }
            }
        }
        int iA076 = c84273vu.A07();
        int iA065 = c84273vu.A06();
        boolean z13 = c84273vu.A0I;
        boolean z14 = c84273vu.A0G;
        int i33 = c84423w9.A03;
        int iResolveSizeAndState = View.resolveSizeAndState(iA076 + c84423w9.A05, i2, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(iA065 + i33, i, 0) & 16777215;
        int iMin3 = Math.min(constraintLayout.A02, iResolveSizeAndState & 16777215);
        int iMin4 = Math.min(constraintLayout.A01, iResolveSizeAndState2);
        if (z13) {
            iMin3 |= EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING;
        }
        if (z14) {
            iMin4 |= EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING;
        }
        constraintLayout.setMeasuredDimension(iMin3, iMin4);
    }

    private final C91044Mv A04(View view) {
        if (view == this) {
            return this.A08;
        }
        if (view == null) {
            return null;
        }
        if (!(view.getLayoutParams() instanceof C125605vf)) {
            view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
            if (!(view.getLayoutParams() instanceof C125605vf)) {
                return null;
            }
        }
        return ((C125605vf) view.getLayoutParams()).A0x;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C125605vf;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) throws NumberFormatException {
        Object tag;
        int size;
        ArrayList arrayList = this.A0C;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            int i = 0;
            do {
                arrayList.get(i);
                i++;
            } while (i < size);
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        int i8 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + i8;
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void forceLayout() {
        this.A0E = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C125605vf(-2, -2);
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        String str;
        Context context = getContext();
        C125605vf c125605vf = new C125605vf(context, attributeSet);
        c125605vf.A0U = -1;
        c125605vf.A0V = -1;
        c125605vf.A01 = -1.0f;
        c125605vf.A12 = true;
        c125605vf.A0X = -1;
        c125605vf.A0Y = -1;
        c125605vf.A0p = -1;
        c125605vf.A0q = -1;
        c125605vf.A0u = -1;
        c125605vf.A0t = -1;
        c125605vf.A0G = -1;
        c125605vf.A0F = -1;
        c125605vf.A0C = -1;
        c125605vf.A0E = -1;
        c125605vf.A0D = -1;
        c125605vf.A0H = -1;
        c125605vf.A0I = 0;
        c125605vf.A00 = 0.0f;
        c125605vf.A0r = -1;
        c125605vf.A0s = -1;
        c125605vf.A0M = -1;
        c125605vf.A0L = -1;
        c125605vf.A0Q = Integer.MIN_VALUE;
        c125605vf.A0T = Integer.MIN_VALUE;
        c125605vf.A0R = Integer.MIN_VALUE;
        c125605vf.A0O = Integer.MIN_VALUE;
        c125605vf.A0S = Integer.MIN_VALUE;
        c125605vf.A0P = Integer.MIN_VALUE;
        c125605vf.A0N = Integer.MIN_VALUE;
        c125605vf.A0B = 0;
        c125605vf.A19 = true;
        c125605vf.A13 = true;
        c125605vf.A02 = 0.5f;
        c125605vf.A09 = 0.5f;
        c125605vf.A0z = null;
        c125605vf.A04 = 0.0f;
        c125605vf.A0Z = 1;
        c125605vf.A03 = -1.0f;
        c125605vf.A0A = -1.0f;
        c125605vf.A0W = 0;
        c125605vf.A0v = 0;
        c125605vf.A0j = 0;
        c125605vf.A0i = 0;
        c125605vf.A0n = 0;
        c125605vf.A0m = 0;
        c125605vf.A0l = 0;
        c125605vf.A0k = 0;
        c125605vf.A08 = 1.0f;
        c125605vf.A07 = 1.0f;
        c125605vf.A0J = -1;
        c125605vf.A0K = -1;
        c125605vf.A0o = -1;
        c125605vf.A11 = false;
        c125605vf.A10 = false;
        c125605vf.A0y = null;
        c125605vf.A0w = 0;
        c125605vf.A14 = true;
        c125605vf.A18 = true;
        c125605vf.A17 = false;
        c125605vf.A15 = false;
        c125605vf.A16 = false;
        c125605vf.A0e = -1;
        c125605vf.A0f = -1;
        c125605vf.A0g = -1;
        c125605vf.A0h = -1;
        c125605vf.A0a = Integer.MIN_VALUE;
        c125605vf.A0b = Integer.MIN_VALUE;
        c125605vf.A06 = 0.5f;
        c125605vf.A0x = new C91044Mv();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC84433wA.A01);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            int i2 = AbstractC125705vr.A00.get(index);
            switch (i2) {
                case 1:
                    c125605vf.A0o = typedArrayObtainStyledAttributes.getInt(index, c125605vf.A0o);
                    continue;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, c125605vf.A0H);
                    c125605vf.A0H = resourceId;
                    if (resourceId == -1) {
                        c125605vf.A0H = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                case 3:
                    c125605vf.A0I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c125605vf.A0I);
                    continue;
                case 4:
                    float f = typedArrayObtainStyledAttributes.getFloat(index, c125605vf.A00) % 360.0f;
                    c125605vf.A00 = f;
                    if (f < 0.0f) {
                        c125605vf.A00 = (360.0f - f) % 360.0f;
                    } else {
                        continue;
                    }
                case 5:
                    c125605vf.A0U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c125605vf.A0U);
                    continue;
                case 6:
                    c125605vf.A0V = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c125605vf.A0V);
                    continue;
                case 7:
                    c125605vf.A01 = typedArrayObtainStyledAttributes.getFloat(index, c125605vf.A01);
                    continue;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, c125605vf.A0X);
                    c125605vf.A0X = resourceId2;
                    if (resourceId2 == -1) {
                        c125605vf.A0X = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, c125605vf.A0Y);
                    c125605vf.A0Y = resourceId3;
                    if (resourceId3 == -1) {
                        c125605vf.A0Y = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, c125605vf.A0p);
                    c125605vf.A0p = resourceId4;
                    if (resourceId4 == -1) {
                        c125605vf.A0p = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, c125605vf.A0q);
                    c125605vf.A0q = resourceId5;
                    if (resourceId5 == -1) {
                        c125605vf.A0q = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, c125605vf.A0u);
                    c125605vf.A0u = resourceId6;
                    if (resourceId6 == -1) {
                        c125605vf.A0u = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, c125605vf.A0t);
                    c125605vf.A0t = resourceId7;
                    if (resourceId7 == -1) {
                        c125605vf.A0t = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, c125605vf.A0G);
                    c125605vf.A0G = resourceId8;
                    if (resourceId8 == -1) {
                        c125605vf.A0G = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, c125605vf.A0F);
                    c125605vf.A0F = resourceId9;
                    if (resourceId9 == -1) {
                        c125605vf.A0F = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, c125605vf.A0C);
                    c125605vf.A0C = resourceId10;
                    if (resourceId10 == -1) {
                        c125605vf.A0C = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, c125605vf.A0r);
                    c125605vf.A0r = resourceId11;
                    if (resourceId11 == -1) {
                        c125605vf.A0r = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, c125605vf.A0s);
                    c125605vf.A0s = resourceId12;
                    if (resourceId12 == -1) {
                        c125605vf.A0s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, c125605vf.A0M);
                    c125605vf.A0M = resourceId13;
                    if (resourceId13 == -1) {
                        c125605vf.A0M = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, c125605vf.A0L);
                    c125605vf.A0L = resourceId14;
                    if (resourceId14 == -1) {
                        c125605vf.A0L = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                case 21:
                    c125605vf.A0Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c125605vf.A0Q);
                    continue;
                case 22:
                    c125605vf.A0T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c125605vf.A0T);
                    continue;
                case 23:
                    c125605vf.A0R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c125605vf.A0R);
                    continue;
                case 24:
                    c125605vf.A0O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c125605vf.A0O);
                    continue;
                case 25:
                    c125605vf.A0S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c125605vf.A0S);
                    continue;
                case 26:
                    c125605vf.A0P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c125605vf.A0P);
                    continue;
                case 27:
                    c125605vf.A11 = typedArrayObtainStyledAttributes.getBoolean(index, c125605vf.A11);
                    continue;
                case 28:
                    c125605vf.A10 = typedArrayObtainStyledAttributes.getBoolean(index, c125605vf.A10);
                    continue;
                case 29:
                    c125605vf.A02 = typedArrayObtainStyledAttributes.getFloat(index, c125605vf.A02);
                    continue;
                case 30:
                    c125605vf.A09 = typedArrayObtainStyledAttributes.getFloat(index, c125605vf.A09);
                    continue;
                case 31:
                    int i3 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    c125605vf.A0j = i3;
                    if (i3 == 1) {
                        str = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.";
                        break;
                    }
                case 32:
                    int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    c125605vf.A0i = i4;
                    if (i4 == 1) {
                        str = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.";
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    try {
                        c125605vf.A0n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c125605vf.A0n);
                        continue;
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c125605vf.A0n) == -2) {
                            c125605vf.A0n = -2;
                        }
                    }
                case 34:
                    try {
                        c125605vf.A0l = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c125605vf.A0l);
                        continue;
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c125605vf.A0l) == -2) {
                            c125605vf.A0l = -2;
                        }
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    c125605vf.A08 = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, c125605vf.A08));
                    c125605vf.A0j = 2;
                    continue;
                case 36:
                    try {
                        c125605vf.A0m = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c125605vf.A0m);
                        continue;
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c125605vf.A0m) == -2) {
                            c125605vf.A0m = -2;
                        }
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    try {
                        c125605vf.A0k = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c125605vf.A0k);
                        continue;
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c125605vf.A0k) == -2) {
                            c125605vf.A0k = -2;
                        }
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    c125605vf.A07 = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, c125605vf.A07));
                    c125605vf.A0i = 2;
                    continue;
                default:
                    switch (i2) {
                        case 44:
                            C4Np.A06(c125605vf, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            c125605vf.A03 = typedArrayObtainStyledAttributes.getFloat(index, c125605vf.A03);
                            break;
                        case 46:
                            c125605vf.A0A = typedArrayObtainStyledAttributes.getFloat(index, c125605vf.A0A);
                            break;
                        case 47:
                            c125605vf.A0W = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                            c125605vf.A0v = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            c125605vf.A0J = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c125605vf.A0J);
                            break;
                        case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                            c125605vf.A0K = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c125605vf.A0K);
                            break;
                        case 51:
                            c125605vf.A0y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, c125605vf.A0E);
                            c125605vf.A0E = resourceId15;
                            if (resourceId15 == -1) {
                                c125605vf.A0E = typedArrayObtainStyledAttributes.getInt(index, -1);
                                break;
                            } else {
                                break;
                            }
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, c125605vf.A0D);
                            c125605vf.A0D = resourceId16;
                            if (resourceId16 == -1) {
                                c125605vf.A0D = typedArrayObtainStyledAttributes.getInt(index, -1);
                                break;
                            } else {
                                break;
                            }
                        case 54:
                            c125605vf.A0B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c125605vf.A0B);
                            break;
                        case 55:
                            c125605vf.A0N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c125605vf.A0N);
                            break;
                        default:
                            switch (i2) {
                                case 64:
                                    C4Np.A05(typedArrayObtainStyledAttributes, c125605vf, index, 0);
                                    c125605vf.A19 = true;
                                    break;
                                case 65:
                                    C4Np.A05(typedArrayObtainStyledAttributes, c125605vf, index, 1);
                                    c125605vf.A13 = true;
                                    break;
                                case 66:
                                    c125605vf.A0w = typedArrayObtainStyledAttributes.getInt(index, c125605vf.A0w);
                                    break;
                                case 67:
                                    c125605vf.A12 = typedArrayObtainStyledAttributes.getBoolean(index, c125605vf.A12);
                                    break;
                                default:
                                    continue;
                            }
                    }
            }
            Log.e("ConstraintLayout", str);
        }
        typedArrayObtainStyledAttributes.recycle();
        c125605vf.A00();
        return c125605vf;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            C125605vf c125605vf = (C125605vf) childAt.getLayoutParams();
            C91044Mv c91044Mv = c125605vf.A0x;
            if (childAt.getVisibility() != 8 || c125605vf.A15 || c125605vf.A16 || zIsInEditMode) {
                int iA08 = c91044Mv.A08();
                int iA09 = c91044Mv.A09();
                childAt.layout(iA08, iA09, c91044Mv.A07() + iA08, c91044Mv.A06() + iA09);
            }
        }
        ArrayList arrayList = this.A0C;
        int size = arrayList.size();
        if (size > 0) {
            do {
                ((AbstractC125615vh) arrayList.get(i5)).A06();
                i5++;
            } while (i5 < size);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:377:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x017b A[PHI: r1
      0x017b: PHI (r1v36 android.view.View) = (r1v35 android.view.View), (r1v46 android.view.View) binds: [B:435:0x0154, B:439:0x0179] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x04fe  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        boolean z;
        C91044Mv c91044Mv;
        Integer num;
        Integer num2;
        int i3;
        C91044Mv c91044Mv2;
        C91044Mv c91044Mv3;
        C91044Mv c91044Mv4;
        Integer num3;
        int i4;
        C91044Mv c91044Mv5;
        C91044Mv c91044Mv6;
        Integer num4;
        int i5;
        C91044Mv c91044Mv7;
        Integer num5;
        Integer num6;
        int i6;
        int i7;
        C91044Mv c91044Mv8;
        C91044Mv c91044Mv9;
        int i8;
        C91044Mv c91044Mv10;
        Integer num7;
        int i9;
        int i10;
        C91044Mv c91044Mv11;
        C91044Mv c91044Mv12;
        Integer num8;
        int i11;
        Integer num9;
        float f;
        C91044Mv c91044Mv13;
        Integer num10;
        C84293vw c84293vwA0A;
        int length;
        float fAbs;
        int i12;
        C91044Mv c91044Mv14;
        boolean z2 = this.A0E;
        this.A0E = z2;
        if (!z2) {
            int childCount = getChildCount();
            int i13 = 0;
            while (true) {
                if (i13 >= childCount) {
                    break;
                }
                if (getChildAt(i13).isLayoutRequested()) {
                    this.A0E = true;
                    break;
                }
                i13++;
            }
        }
        C84273vu c84273vu = this.A08;
        Context context = getContext();
        if ((context.getApplicationInfo().flags & 4194304) != 0) {
            z = 1 == getLayoutDirection();
        }
        c84273vu.A0H = z;
        if (this.A0E) {
            this.A0E = false;
            int childCount2 = getChildCount();
            int i14 = 0;
            while (true) {
                if (i14 >= childCount2) {
                    break;
                }
                if (getChildAt(i14).isLayoutRequested()) {
                    boolean zIsInEditMode = isInEditMode();
                    int childCount3 = getChildCount();
                    for (int i15 = 0; i15 < childCount3; i15++) {
                        C91044Mv c91044MvA04 = A04(getChildAt(i15));
                        if (c91044MvA04 != null) {
                            c91044MvA04.A0C();
                        }
                    }
                    if (zIsInEditMode) {
                        for (int i16 = 0; i16 < childCount3; i16++) {
                            View childAt = getChildAt(i16);
                            try {
                                String resourceName = getResources().getResourceName(childAt.getId());
                                Integer numValueOf = Integer.valueOf(childAt.getId());
                                if (resourceName != null) {
                                    if (this.A0D == null) {
                                        this.A0D = AnonymousClass001.A0w();
                                    }
                                    String strSubstring = resourceName;
                                    int iIndexOf = resourceName.indexOf("/");
                                    if (iIndexOf != -1) {
                                        strSubstring = resourceName.substring(iIndexOf + 1);
                                    }
                                    this.A0D.put(strSubstring, numValueOf);
                                }
                                int iIndexOf2 = resourceName.indexOf(47);
                                if (iIndexOf2 != -1) {
                                    resourceName = resourceName.substring(iIndexOf2 + 1);
                                }
                                int id = childAt.getId();
                                if (id == 0) {
                                    c91044Mv14 = c84273vu;
                                    c91044Mv14.A0n = resourceName;
                                } else {
                                    View viewFindViewById = (View) this.A06.get(id);
                                    if (viewFindViewById != null) {
                                        if (viewFindViewById == this) {
                                            c91044Mv14 = ((C125605vf) viewFindViewById.getLayoutParams()).A0x;
                                        }
                                        c91044Mv14.A0n = resourceName;
                                    } else {
                                        viewFindViewById = findViewById(id);
                                        if (viewFindViewById != null) {
                                            if (viewFindViewById != this && viewFindViewById.getParent() == this) {
                                                onViewAdded(viewFindViewById);
                                            }
                                            if (viewFindViewById == this) {
                                            }
                                            c91044Mv14.A0n = resourceName;
                                        } else {
                                            c91044Mv14 = null;
                                            c91044Mv14.A0n = resourceName;
                                        }
                                    }
                                }
                            } catch (Resources.NotFoundException unused) {
                            }
                        }
                    }
                    if (this.A00 != -1) {
                        for (int i17 = 0; i17 < childCount3; i17++) {
                            getChildAt(i17).getId();
                        }
                    }
                    C4Np c4Np = this.A0B;
                    if (c4Np != null) {
                        c4Np.A09(this);
                    }
                    ((AbstractC91034Mu) c84273vu).A00.clear();
                    ArrayList arrayList = this.A0C;
                    int size = arrayList.size();
                    int i18 = 0;
                    if (size > 0) {
                        do {
                            AbstractC125615vh abstractC125615vh = (AbstractC125615vh) arrayList.get(i18);
                            if (abstractC125615vh.isInEditMode()) {
                                AbstractC125615vh.A02(abstractC125615vh, abstractC125615vh.A03);
                            }
                            InterfaceC93144Ya interfaceC93144Ya = abstractC125615vh.A02;
                            if (interfaceC93144Ya != null) {
                                C4OE c4oe = (C4OE) interfaceC93144Ya;
                                c4oe.A00 = 0;
                                Arrays.fill(c4oe.A01, (Object) null);
                                for (int i19 = 0; i19 < abstractC125615vh.A00; i19++) {
                                    int i20 = abstractC125615vh.A05[i19];
                                    SparseArray sparseArray = this.A06;
                                    View view = (View) sparseArray.get(i20);
                                    if (view == null) {
                                        HashMap map = abstractC125615vh.A04;
                                        String str = (String) map.get(Integer.valueOf(i20));
                                        int iA00 = AbstractC125615vh.A00(abstractC125615vh, this, str);
                                        if (iA00 != 0) {
                                            abstractC125615vh.A05[i19] = iA00;
                                            map.put(Integer.valueOf(iA00), str);
                                            view = (View) sparseArray.get(iA00);
                                            if (view != null) {
                                                InterfaceC93144Ya interfaceC93144Ya2 = abstractC125615vh.A02;
                                                C91044Mv c91044MvA042 = A04(view);
                                                C4OE c4oe2 = (C4OE) interfaceC93144Ya2;
                                                if (c91044MvA042 != c4oe2 && c91044MvA042 != null) {
                                                    int i21 = c4oe2.A00 + 1;
                                                    C91044Mv[] c91044MvArr = c4oe2.A01;
                                                    int length2 = c91044MvArr.length;
                                                    if (i21 > length2) {
                                                        c91044MvArr = (C91044Mv[]) Arrays.copyOf(c91044MvArr, length2 * 2);
                                                        c4oe2.A01 = c91044MvArr;
                                                    }
                                                    int i22 = c4oe2.A00;
                                                    c91044MvArr[i22] = c91044MvA042;
                                                    c4oe2.A00 = i22 + 1;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            i18++;
                        } while (i18 < size);
                    }
                    for (int i23 = 0; i23 < childCount3; i23++) {
                        getChildAt(i23);
                    }
                    SparseArray sparseArray2 = this.A07;
                    sparseArray2.clear();
                    sparseArray2.put(0, c84273vu);
                    sparseArray2.put(getId(), c84273vu);
                    for (int i24 = 0; i24 < childCount3; i24++) {
                        View childAt2 = getChildAt(i24);
                        sparseArray2.put(childAt2.getId(), A04(childAt2));
                    }
                    int i25 = 0;
                    while (true) {
                        int i26 = i25;
                        if (i26 >= childCount3) {
                            break;
                        }
                        View childAt3 = getChildAt(i26);
                        C91044Mv c91044MvA043 = A04(childAt3);
                        if (c91044MvA043 != null) {
                            C125605vf c125605vf = (C125605vf) childAt3.getLayoutParams();
                            ((AbstractC91034Mu) c84273vu).A00.add(c91044MvA043);
                            C91044Mv c91044Mv15 = c91044MvA043.A0h;
                            if (c91044Mv15 != null) {
                                ((AbstractC91034Mu) c91044Mv15).A00.remove(c91044MvA043);
                                c91044MvA043.A0C();
                            }
                            c91044MvA043.A0h = c84273vu;
                            c125605vf.A00();
                            c91044MvA043.A0R = childAt3.getVisibility();
                            c91044MvA043.A0m = childAt3;
                            if (childAt3 instanceof AbstractC125615vh) {
                                ((AbstractC125615vh) childAt3).A09(c91044MvA043, c84273vu.A0H);
                            }
                            if (c125605vf.A15) {
                                C125625vi c125625vi = (C125625vi) c91044MvA043;
                                int i27 = c125605vf.A0c;
                                int i28 = c125605vf.A0d;
                                float f2 = c125605vf.A05;
                                if (f2 != -1.0f) {
                                    if (f2 > -1.0f) {
                                        c125625vi.A00 = f2;
                                        c125625vi.A02 = -1;
                                        c125625vi.A03 = -1;
                                    }
                                } else if (i27 != -1) {
                                    if (i27 > -1) {
                                        c125625vi.A00 = -1.0f;
                                        c125625vi.A02 = i27;
                                        c125625vi.A03 = -1;
                                    }
                                } else if (i28 != -1 && i28 > -1) {
                                    c125625vi.A00 = -1.0f;
                                    c125625vi.A02 = -1;
                                    c125625vi.A03 = i28;
                                }
                            } else {
                                int i29 = c125605vf.A0e;
                                int i30 = c125605vf.A0f;
                                int i31 = c125605vf.A0g;
                                int i32 = c125605vf.A0h;
                                int i33 = c125605vf.A0a;
                                int i34 = c125605vf.A0b;
                                float f3 = c125605vf.A06;
                                int i35 = c125605vf.A0H;
                                if (i35 != -1) {
                                    C91044Mv c91044Mv16 = (C91044Mv) sparseArray2.get(i35);
                                    if (c91044Mv16 != null) {
                                        float f4 = c125605vf.A00;
                                        int i36 = c125605vf.A0I;
                                        Integer num11 = C0RG.A0u;
                                        c91044MvA043.A0M(c91044Mv16, num11, num11, i36, 0);
                                        c91044MvA043.A00 = f4;
                                    }
                                } else if (i29 != -1) {
                                    C91044Mv c91044Mv17 = (C91044Mv) sparseArray2.get(i29);
                                    if (c91044Mv17 != null) {
                                        num = C0RG.A01;
                                        i3 = ((ViewGroup.MarginLayoutParams) c125605vf).leftMargin;
                                        c91044Mv2 = c91044MvA043;
                                        c91044Mv3 = c91044Mv17;
                                        num2 = num;
                                        c91044Mv2.A0M(c91044Mv3, num, num2, i3, i33);
                                    }
                                    if (i31 == -1) {
                                        C91044Mv c91044Mv18 = (C91044Mv) sparseArray2.get(i31);
                                        if (c91044Mv18 != null) {
                                            num3 = C0RG.A0N;
                                            num4 = C0RG.A01;
                                            i4 = ((ViewGroup.MarginLayoutParams) c125605vf).rightMargin;
                                            c91044Mv5 = c91044MvA043;
                                            c91044Mv6 = c91044Mv18;
                                            c91044Mv5.A0M(c91044Mv6, num3, num4, i4, i34);
                                        }
                                        i5 = c125605vf.A0u;
                                        if (i5 == -1) {
                                            C91044Mv c91044Mv19 = (C91044Mv) sparseArray2.get(i5);
                                            if (c91044Mv19 != null) {
                                                num5 = C0RG.A0C;
                                                i6 = ((ViewGroup.MarginLayoutParams) c125605vf).topMargin;
                                                i7 = c125605vf.A0T;
                                                c91044Mv8 = c91044MvA043;
                                                c91044Mv9 = c91044Mv19;
                                                num6 = num5;
                                                c91044Mv8.A0M(c91044Mv9, num5, num6, i6, i7);
                                            }
                                            i8 = c125605vf.A0G;
                                            if (i8 == -1) {
                                                C91044Mv c91044Mv20 = (C91044Mv) sparseArray2.get(i8);
                                                if (c91044Mv20 != null) {
                                                    num7 = C0RG.A0Y;
                                                    num8 = C0RG.A0C;
                                                    i9 = ((ViewGroup.MarginLayoutParams) c125605vf).bottomMargin;
                                                    i10 = c125605vf.A0O;
                                                    c91044Mv11 = c91044MvA043;
                                                    c91044Mv12 = c91044Mv20;
                                                    c91044Mv11.A0M(c91044Mv12, num7, num8, i9, i10);
                                                }
                                                i11 = c125605vf.A0C;
                                                if (i11 == -1) {
                                                    num9 = C0RG.A0j;
                                                } else {
                                                    i11 = c125605vf.A0E;
                                                    if (i11 != -1) {
                                                        num9 = C0RG.A0C;
                                                    } else {
                                                        i11 = c125605vf.A0D;
                                                        if (i11 != -1) {
                                                            num9 = C0RG.A0Y;
                                                        }
                                                        if (f3 >= 0.0f) {
                                                            c91044MvA043.A02 = f3;
                                                        }
                                                        f = c125605vf.A09;
                                                        if (f >= 0.0f) {
                                                            c91044MvA043.A06 = f;
                                                        }
                                                    }
                                                }
                                                View view2 = (View) this.A06.get(i11);
                                                c91044Mv13 = (C91044Mv) sparseArray2.get(i11);
                                                if (c91044Mv13 != null && view2 != null && (view2.getLayoutParams() instanceof C125605vf)) {
                                                    c125605vf.A17 = true;
                                                    num10 = C0RG.A0j;
                                                    if (num9 == num10) {
                                                        C125605vf c125605vf2 = (C125605vf) view2.getLayoutParams();
                                                        c125605vf2.A17 = true;
                                                        c125605vf2.A0x.A0p = true;
                                                    }
                                                    C84293vw c84293vwA0A2 = c91044MvA043.A0A(num10);
                                                    c84293vwA0A = c91044Mv13.A0A(num9);
                                                    int i37 = c125605vf.A0B;
                                                    int i38 = c125605vf.A0N;
                                                    if (c84293vwA0A != null) {
                                                        c84293vwA0A2.A03();
                                                    } else {
                                                        c84293vwA0A2.A04 = c84293vwA0A;
                                                        HashSet hashSetA0x = c84293vwA0A.A05;
                                                        if (hashSetA0x == null) {
                                                            hashSetA0x = AnonymousClass001.A0x();
                                                            c84293vwA0A.A05 = hashSetA0x;
                                                        }
                                                        hashSetA0x.add(c84293vwA0A2);
                                                        c84293vwA0A2.A02 = i37;
                                                        c84293vwA0A2.A01 = i38;
                                                    }
                                                    c91044MvA043.A0p = true;
                                                    c91044MvA043.A0A(C0RG.A0C).A03();
                                                    c91044MvA043.A0A(C0RG.A0Y).A03();
                                                }
                                                if (f3 >= 0.0f) {
                                                }
                                                f = c125605vf.A09;
                                                if (f >= 0.0f) {
                                                }
                                            } else {
                                                int i39 = c125605vf.A0F;
                                                if (i39 != -1 && (c91044Mv10 = (C91044Mv) sparseArray2.get(i39)) != null) {
                                                    num7 = C0RG.A0Y;
                                                    i9 = ((ViewGroup.MarginLayoutParams) c125605vf).bottomMargin;
                                                    i10 = c125605vf.A0O;
                                                    c91044Mv11 = c91044MvA043;
                                                    c91044Mv12 = c91044Mv10;
                                                    num8 = num7;
                                                    c91044Mv11.A0M(c91044Mv12, num7, num8, i9, i10);
                                                }
                                                i11 = c125605vf.A0C;
                                                if (i11 == -1) {
                                                }
                                                View view22 = (View) this.A06.get(i11);
                                                c91044Mv13 = (C91044Mv) sparseArray2.get(i11);
                                                if (c91044Mv13 != null) {
                                                    c125605vf.A17 = true;
                                                    num10 = C0RG.A0j;
                                                    if (num9 == num10) {
                                                    }
                                                    C84293vw c84293vwA0A22 = c91044MvA043.A0A(num10);
                                                    c84293vwA0A = c91044Mv13.A0A(num9);
                                                    int i372 = c125605vf.A0B;
                                                    int i382 = c125605vf.A0N;
                                                    if (c84293vwA0A != null) {
                                                    }
                                                    c91044MvA043.A0p = true;
                                                    c91044MvA043.A0A(C0RG.A0C).A03();
                                                    c91044MvA043.A0A(C0RG.A0Y).A03();
                                                }
                                                if (f3 >= 0.0f) {
                                                }
                                                f = c125605vf.A09;
                                                if (f >= 0.0f) {
                                                }
                                            }
                                        } else {
                                            int i40 = c125605vf.A0t;
                                            if (i40 != -1 && (c91044Mv7 = (C91044Mv) sparseArray2.get(i40)) != null) {
                                                num5 = C0RG.A0C;
                                                num6 = C0RG.A0Y;
                                                i6 = ((ViewGroup.MarginLayoutParams) c125605vf).topMargin;
                                                i7 = c125605vf.A0T;
                                                c91044Mv8 = c91044MvA043;
                                                c91044Mv9 = c91044Mv7;
                                                c91044Mv8.A0M(c91044Mv9, num5, num6, i6, i7);
                                            }
                                            i8 = c125605vf.A0G;
                                            if (i8 == -1) {
                                            }
                                        }
                                    } else {
                                        if (i32 != -1 && (c91044Mv4 = (C91044Mv) sparseArray2.get(i32)) != null) {
                                            num3 = C0RG.A0N;
                                            i4 = ((ViewGroup.MarginLayoutParams) c125605vf).rightMargin;
                                            c91044Mv5 = c91044MvA043;
                                            c91044Mv6 = c91044Mv4;
                                            num4 = num3;
                                            c91044Mv5.A0M(c91044Mv6, num3, num4, i4, i34);
                                        }
                                        i5 = c125605vf.A0u;
                                        if (i5 == -1) {
                                        }
                                    }
                                } else {
                                    if (i30 != -1 && (c91044Mv = (C91044Mv) sparseArray2.get(i30)) != null) {
                                        num = C0RG.A01;
                                        num2 = C0RG.A0N;
                                        i3 = ((ViewGroup.MarginLayoutParams) c125605vf).leftMargin;
                                        c91044Mv2 = c91044MvA043;
                                        c91044Mv3 = c91044Mv;
                                        c91044Mv2.A0M(c91044Mv3, num, num2, i3, i33);
                                    }
                                    if (i31 == -1) {
                                    }
                                }
                                if (zIsInEditMode && ((i12 = c125605vf.A0J) != -1 || c125605vf.A0K != -1)) {
                                    int i41 = c125605vf.A0K;
                                    c91044MvA043.A0V = i12;
                                    c91044MvA043.A0W = i41;
                                }
                                if (c125605vf.A14) {
                                    c91044MvA043.A11[0] = C0RG.A00;
                                    int i42 = ((ViewGroup.LayoutParams) c125605vf).width;
                                    c91044MvA043.A0F(i42);
                                    if (i42 == -2) {
                                        c91044MvA043.A11[0] = C0RG.A01;
                                    }
                                } else if (((ViewGroup.LayoutParams) c125605vf).width == -1) {
                                    c91044MvA043.A11[0] = c125605vf.A11 ? C0RG.A0C : C0RG.A0N;
                                    c91044MvA043.A0A(C0RG.A01).A02 = ((ViewGroup.MarginLayoutParams) c125605vf).leftMargin;
                                    c91044MvA043.A0A(C0RG.A0N).A02 = ((ViewGroup.MarginLayoutParams) c125605vf).rightMargin;
                                } else {
                                    c91044MvA043.A11[0] = C0RG.A0C;
                                    c91044MvA043.A0F(0);
                                }
                                if (c125605vf.A18) {
                                    c91044MvA043.A11[1] = C0RG.A00;
                                    int i43 = ((ViewGroup.LayoutParams) c125605vf).height;
                                    c91044MvA043.A0E(i43);
                                    if (i43 == -2) {
                                        c91044MvA043.A11[1] = C0RG.A01;
                                    }
                                } else if (((ViewGroup.LayoutParams) c125605vf).height == -1) {
                                    c91044MvA043.A11[1] = c125605vf.A10 ? C0RG.A0C : C0RG.A0N;
                                    c91044MvA043.A0A(C0RG.A0C).A02 = ((ViewGroup.MarginLayoutParams) c125605vf).topMargin;
                                    c91044MvA043.A0A(C0RG.A0Y).A02 = ((ViewGroup.MarginLayoutParams) c125605vf).bottomMargin;
                                } else {
                                    c91044MvA043.A11[1] = C0RG.A0C;
                                    c91044MvA043.A0E(0);
                                }
                                String str2 = c125605vf.A0z;
                                if (str2 == null || (length = str2.length()) == 0) {
                                    c91044MvA043.A01 = 0.0f;
                                } else {
                                    int iIndexOf3 = str2.indexOf(44);
                                    int i44 = 0;
                                    int i45 = -1;
                                    if (iIndexOf3 > 0 && iIndexOf3 < length - 1) {
                                        String strSubstring2 = str2.substring(0, iIndexOf3);
                                        if (!strSubstring2.equalsIgnoreCase("W")) {
                                            i44 = -1;
                                            if (strSubstring2.equalsIgnoreCase("H")) {
                                                i44 = 1;
                                            }
                                        }
                                        i45 = i44;
                                        i44 = iIndexOf3 + 1;
                                    }
                                    int iIndexOf4 = str2.indexOf(58);
                                    if (iIndexOf4 < 0 || iIndexOf4 >= length - 1) {
                                        String strSubstring3 = str2.substring(i44);
                                        if (strSubstring3.length() > 0) {
                                            fAbs = Float.parseFloat(strSubstring3);
                                            if (fAbs > 0.0f) {
                                                c91044MvA043.A01 = fAbs;
                                                c91044MvA043.A09 = i45;
                                            }
                                        }
                                    } else {
                                        String strSubstring4 = str2.substring(i44, iIndexOf4);
                                        String strSubstring5 = str2.substring(iIndexOf4 + 1);
                                        if (strSubstring4.length() > 0 && strSubstring5.length() > 0) {
                                            try {
                                                float f5 = Float.parseFloat(strSubstring4);
                                                float f6 = Float.parseFloat(strSubstring5);
                                                if (f5 > 0.0f && f6 > 0.0f) {
                                                    fAbs = i45 == 1 ? Math.abs(f6 / f5) : Math.abs(f5 / f6);
                                                    if (fAbs > 0.0f) {
                                                    }
                                                }
                                            } catch (NumberFormatException unused2) {
                                            }
                                        }
                                    }
                                }
                                float f7 = c125605vf.A03;
                                float[] fArr = c91044MvA043.A0v;
                                fArr[0] = f7;
                                fArr[1] = c125605vf.A0A;
                                c91044MvA043.A0C = c125605vf.A0W;
                                c91044MvA043.A0P = c125605vf.A0v;
                                int i46 = c125605vf.A0w;
                                if (i46 >= 0 && i46 <= 3) {
                                    c91044MvA043.A0U = i46;
                                }
                                int i47 = c125605vf.A0j;
                                int i48 = c125605vf.A0n;
                                int i49 = c125605vf.A0l;
                                float f8 = c125605vf.A08;
                                c91044MvA043.A0H = i47;
                                c91044MvA043.A0L = i48;
                                if (i49 == Integer.MAX_VALUE) {
                                    i49 = 0;
                                }
                                c91044MvA043.A0J = i49;
                                c91044MvA043.A04 = f8;
                                if (f8 > 0.0f && f8 < 1.0f && i47 == 0) {
                                    c91044MvA043.A0H = 2;
                                }
                                int i50 = c125605vf.A0i;
                                int i51 = c125605vf.A0m;
                                int i52 = c125605vf.A0k;
                                float f9 = c125605vf.A07;
                                c91044MvA043.A0G = i50;
                                c91044MvA043.A0K = i51;
                                if (i52 == Integer.MAX_VALUE) {
                                    i52 = 0;
                                }
                                c91044MvA043.A0I = i52;
                                c91044MvA043.A03 = f9;
                                if (f9 > 0.0f && f9 < 1.0f && i50 == 0) {
                                    c91044MvA043.A0G = 2;
                                }
                            }
                        }
                        i25++;
                    }
                    c84273vu.A09.A01(c84273vu);
                } else {
                    i14++;
                }
            }
        }
        int i53 = this.A05;
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size3 = View.MeasureSpec.getSize(i2);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i54 = iMax + iMax2;
        int iMax3 = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax4 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        if (iMax4 > 0) {
            iMax3 = iMax4;
        }
        C84423w9 c84423w9 = this.A09;
        c84423w9.A04 = iMax;
        c84423w9.A02 = iMax2;
        c84423w9.A05 = iMax3;
        c84423w9.A03 = i54;
        c84423w9.A01 = i;
        c84423w9.A00 = i2;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        if (iMax5 > 0 || iMax6 > 0) {
            if ((context.getApplicationInfo().flags & 4194304) == 0 || 1 != getLayoutDirection()) {
            }
            A02(c84273vu, this, i2, i, mode2, mode, i53, i54, size3, iMax, iMax6, size2, iMax3);
        }
        iMax5 = Math.max(0, getPaddingLeft());
        iMax6 = iMax5;
        A02(c84273vu, this, i2, i, mode2, mode, i53, i54, size3, iMax, iMax6, size2, iMax3);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        C91044Mv c91044MvA04 = A04(view);
        if ((view instanceof Guideline) && !(c91044MvA04 instanceof C125625vi)) {
            C125605vf c125605vf = (C125605vf) view.getLayoutParams();
            C125625vi c125625vi = new C125625vi();
            c125605vf.A0x = c125625vi;
            c125605vf.A15 = true;
            c125625vi.A0W(c125605vf.A0o);
        }
        if (view instanceof AbstractC125615vh) {
            AbstractC125615vh abstractC125615vh = (AbstractC125615vh) view;
            abstractC125615vh.A07();
            ((C125605vf) view.getLayoutParams()).A16 = true;
            ArrayList arrayList = this.A0C;
            if (!arrayList.contains(abstractC125615vh)) {
                arrayList.add(abstractC125615vh);
            }
        }
        this.A06.put(view.getId(), view);
        this.A0E = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.A06.remove(view.getId());
        C91044Mv c91044MvA04 = A04(view);
        ((AbstractC91034Mu) this.A08).A00.remove(c91044MvA04);
        c91044MvA04.A0C();
        this.A0C.remove(view);
        this.A0E = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.A0E = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void setId(int i) {
        SparseArray sparseArray = this.A06;
        sparseArray.remove(getId());
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) throws XmlPullParserException, Resources.NotFoundException, NumberFormatException, IOException {
        super(context, attributeSet, i);
        boolean zA01 = C84273vu.A01(this);
        AbstractC76803hP.A0Q(this, zA01 ? 1 : 0);
        this.A0B = null;
        C84423w9.A00(this);
        A01(attributeSet, i, zA01 ? 1 : 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C125605vf c125605vf = new C125605vf(layoutParams);
        c125605vf.A0U = -1;
        c125605vf.A0V = -1;
        c125605vf.A01 = -1.0f;
        c125605vf.A12 = true;
        c125605vf.A0X = -1;
        c125605vf.A0Y = -1;
        c125605vf.A0p = -1;
        c125605vf.A0q = -1;
        c125605vf.A0u = -1;
        c125605vf.A0t = -1;
        c125605vf.A0G = -1;
        c125605vf.A0F = -1;
        c125605vf.A0C = -1;
        c125605vf.A0E = -1;
        c125605vf.A0D = -1;
        c125605vf.A0H = -1;
        c125605vf.A0I = 0;
        c125605vf.A00 = 0.0f;
        c125605vf.A0r = -1;
        c125605vf.A0s = -1;
        c125605vf.A0M = -1;
        c125605vf.A0L = -1;
        c125605vf.A0Q = Integer.MIN_VALUE;
        c125605vf.A0T = Integer.MIN_VALUE;
        c125605vf.A0R = Integer.MIN_VALUE;
        c125605vf.A0O = Integer.MIN_VALUE;
        c125605vf.A0S = Integer.MIN_VALUE;
        c125605vf.A0P = Integer.MIN_VALUE;
        c125605vf.A0N = Integer.MIN_VALUE;
        c125605vf.A0B = 0;
        c125605vf.A19 = true;
        c125605vf.A13 = true;
        c125605vf.A02 = 0.5f;
        c125605vf.A09 = 0.5f;
        c125605vf.A0z = null;
        c125605vf.A04 = 0.0f;
        c125605vf.A0Z = 1;
        c125605vf.A03 = -1.0f;
        c125605vf.A0A = -1.0f;
        c125605vf.A0W = 0;
        c125605vf.A0v = 0;
        c125605vf.A0j = 0;
        c125605vf.A0i = 0;
        c125605vf.A0n = 0;
        c125605vf.A0m = 0;
        c125605vf.A0l = 0;
        c125605vf.A0k = 0;
        c125605vf.A08 = 1.0f;
        c125605vf.A07 = 1.0f;
        c125605vf.A0J = -1;
        c125605vf.A0K = -1;
        c125605vf.A0o = -1;
        c125605vf.A11 = false;
        c125605vf.A10 = false;
        c125605vf.A0y = null;
        c125605vf.A0w = 0;
        c125605vf.A14 = true;
        c125605vf.A18 = true;
        c125605vf.A17 = false;
        c125605vf.A15 = false;
        c125605vf.A16 = false;
        c125605vf.A0e = -1;
        c125605vf.A0f = -1;
        c125605vf.A0g = -1;
        c125605vf.A0h = -1;
        c125605vf.A0a = Integer.MIN_VALUE;
        c125605vf.A0b = Integer.MIN_VALUE;
        c125605vf.A06 = 0.5f;
        c125605vf.A0x = new C91044Mv();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) c125605vf).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) c125605vf).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) c125605vf).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) c125605vf).bottomMargin = marginLayoutParams.bottomMargin;
            c125605vf.setMarginStart(marginLayoutParams.getMarginStart());
            c125605vf.setMarginEnd(marginLayoutParams.getMarginEnd());
        }
        if (layoutParams instanceof C125605vf) {
            C125605vf c125605vf2 = (C125605vf) layoutParams;
            c125605vf.A0U = c125605vf2.A0U;
            c125605vf.A0V = c125605vf2.A0V;
            c125605vf.A01 = c125605vf2.A01;
            c125605vf.A12 = c125605vf2.A12;
            c125605vf.A0X = c125605vf2.A0X;
            c125605vf.A0Y = c125605vf2.A0Y;
            c125605vf.A0p = c125605vf2.A0p;
            c125605vf.A0q = c125605vf2.A0q;
            c125605vf.A0u = c125605vf2.A0u;
            c125605vf.A0t = c125605vf2.A0t;
            c125605vf.A0G = c125605vf2.A0G;
            c125605vf.A0F = c125605vf2.A0F;
            c125605vf.A0C = c125605vf2.A0C;
            c125605vf.A0E = c125605vf2.A0E;
            c125605vf.A0D = c125605vf2.A0D;
            c125605vf.A0H = c125605vf2.A0H;
            c125605vf.A0I = c125605vf2.A0I;
            c125605vf.A00 = c125605vf2.A00;
            c125605vf.A0r = c125605vf2.A0r;
            c125605vf.A0s = c125605vf2.A0s;
            c125605vf.A0M = c125605vf2.A0M;
            c125605vf.A0L = c125605vf2.A0L;
            c125605vf.A0Q = c125605vf2.A0Q;
            c125605vf.A0T = c125605vf2.A0T;
            c125605vf.A0R = c125605vf2.A0R;
            c125605vf.A0O = c125605vf2.A0O;
            c125605vf.A0S = c125605vf2.A0S;
            c125605vf.A0P = c125605vf2.A0P;
            c125605vf.A0N = c125605vf2.A0N;
            c125605vf.A0B = c125605vf2.A0B;
            c125605vf.A02 = c125605vf2.A02;
            c125605vf.A09 = c125605vf2.A09;
            c125605vf.A0z = c125605vf2.A0z;
            c125605vf.A04 = c125605vf2.A04;
            c125605vf.A0Z = c125605vf2.A0Z;
            c125605vf.A03 = c125605vf2.A03;
            c125605vf.A0A = c125605vf2.A0A;
            c125605vf.A0W = c125605vf2.A0W;
            c125605vf.A0v = c125605vf2.A0v;
            c125605vf.A11 = c125605vf2.A11;
            c125605vf.A10 = c125605vf2.A10;
            c125605vf.A0j = c125605vf2.A0j;
            c125605vf.A0i = c125605vf2.A0i;
            c125605vf.A0n = c125605vf2.A0n;
            c125605vf.A0l = c125605vf2.A0l;
            c125605vf.A0m = c125605vf2.A0m;
            c125605vf.A0k = c125605vf2.A0k;
            c125605vf.A08 = c125605vf2.A08;
            c125605vf.A07 = c125605vf2.A07;
            c125605vf.A0J = c125605vf2.A0J;
            c125605vf.A0K = c125605vf2.A0K;
            c125605vf.A0o = c125605vf2.A0o;
            c125605vf.A14 = c125605vf2.A14;
            c125605vf.A18 = c125605vf2.A18;
            c125605vf.A17 = c125605vf2.A17;
            c125605vf.A15 = c125605vf2.A15;
            c125605vf.A0e = c125605vf2.A0e;
            c125605vf.A0f = c125605vf2.A0f;
            c125605vf.A0g = c125605vf2.A0g;
            c125605vf.A0h = c125605vf2.A0h;
            c125605vf.A0a = c125605vf2.A0a;
            c125605vf.A0b = c125605vf2.A0b;
            c125605vf.A06 = c125605vf2.A06;
            c125605vf.A0y = c125605vf2.A0y;
            c125605vf.A0w = c125605vf2.A0w;
            c125605vf.A0x = c125605vf2.A0x;
            c125605vf.A19 = c125605vf2.A19;
            c125605vf.A13 = c125605vf2.A13;
        }
        return c125605vf;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) throws XmlPullParserException, Resources.NotFoundException, NumberFormatException, IOException {
        super(context, attributeSet);
        this.A06 = new SparseArray();
        this.A0C = new ArrayList(4);
        this.A08 = new C84273vu();
        this.A04 = 0;
        this.A03 = 0;
        this.A02 = Integer.MAX_VALUE;
        this.A01 = Integer.MAX_VALUE;
        this.A0E = true;
        this.A05 = 257;
        this.A0B = null;
        this.A0A = null;
        this.A00 = -1;
        this.A0D = new HashMap();
        this.A07 = new SparseArray();
        this.A09 = new C84423w9(this, this);
        A01(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2) throws XmlPullParserException, Resources.NotFoundException, NumberFormatException, IOException {
        super(context, attributeSet, i, i2);
        AbstractC76803hP.A0Q(this, C84273vu.A01(this) ? 1 : 0);
        this.A0B = null;
        C84423w9.A00(this);
        A01(attributeSet, i, i2);
    }
}
