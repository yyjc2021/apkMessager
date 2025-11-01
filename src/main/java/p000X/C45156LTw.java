package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.extensions.bondishareablecomponent.BondiFiveStarRatingDisplay;
import com.facebook.browser.lite.extensions.bondishareablecomponent.BondiFiveStarRatingDisplayStar;
import com.facebook.browser.lite.extensions.moreinfo.MoreInfoContactRow;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.location.platform.api.Location;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.FbImageView;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.LTw */
/* loaded from: classes9.dex */
public final class C45156LTw extends LL9 {
    public static final String __redex_internal_original_name = "MoreInfoDialogFragment";
    public double A00;
    public double A01;
    public Bundle A02;
    public Bundle A03;
    public NOT A04;
    public OZQ A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public FbUserSession A0C;
    public C45004LJc A0D;
    public final View.OnClickListener A0E = ViewOnClickListenerC48818NbV.A00(this, 29);
    public final View.OnClickListener A0G = ViewOnClickListenerC48818NbV.A00(this, 31);
    public final View.OnClickListener A0I = ViewOnClickListenerC48818NbV.A00(this, 33);
    public final View.OnClickListener A0F = ViewOnClickListenerC48818NbV.A00(this, 30);
    public final View.OnClickListener A0H = ViewOnClickListenerC48818NbV.A00(this, 32);
    public final View.OnClickListener A0J = ViewOnClickListenerC48818NbV.A00(this, 34);

    /* JADX WARN: Removed duplicated region for block: B:305:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x0435 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(C45156LTw c45156LTw) throws Resources.NotFoundException {
        Bundle bundle;
        FbTextView fbTextView;
        MoreInfoContactRow moreInfoContactRow;
        String string;
        MoreInfoContactRow moreInfoContactRow2;
        int i;
        String str;
        GlyphButton glyphButton;
        int i2;
        GlyphButton glyphButton2;
        String string2;
        C45004LJc c45004LJc;
        int iA04;
        FbTextView fbTextView2;
        MoreInfoContactRow moreInfoContactRow3;
        MoreInfoContactRow moreInfoContactRow4;
        MoreInfoContactRow moreInfoContactRow5;
        MoreInfoContactRow moreInfoContactRow6;
        BondiFiveStarRatingDisplay bondiFiveStarRatingDisplay;
        String string3;
        int i3;
        FbTextView fbTextView3;
        String string4;
        String string5;
        MoreInfoContactRow moreInfoContactRow7;
        FbTextView fbTextView4;
        FbTextView fbTextView5;
        String str2;
        int i4;
        MoreInfoContactRow moreInfoContactRow8;
        int i5;
        MoreInfoContactRow moreInfoContactRow9;
        ArrayList<String> stringArrayList;
        String strA0t;
        String str3;
        int i6;
        MoreInfoContactRow moreInfoContactRow10;
        C45004LJc c45004LJc2 = c45156LTw.A0D;
        if (c45004LJc2 == null || (bundle = c45156LTw.A02) == null) {
            return;
        }
        String string6 = bundle.getString("name");
        View.OnClickListener onClickListener = c45156LTw.A0H;
        if (AbstractC29281Ij.A09(string6)) {
            string6 = null;
        }
        int i7 = 0;
        int i8 = string6 == null ? 8 : 0;
        FbTextView fbTextView6 = c45004LJc2.A0N;
        if (fbTextView6 != null) {
            fbTextView6.setVisibility(i8);
        }
        if (string6 != null) {
            C44995LIq c44995LIq = new C44995LIq(onClickListener, 0);
            FbTextView fbTextView7 = c45004LJc2.A0N;
            if (fbTextView7 != null) {
                fbTextView7.setText(string6);
            }
            Context context = c45004LJc2.getContext();
            String strA0t2 = C18N.A0t(context, R.string._name_removed__res_0x7f140018);
            String string7 = context.getString(R.string._name_removed__res_0x7f14001b, string6, strA0t2);
            C24750yX.A0C(string7);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string7);
            int iA08 = AbstractC18130li.A08(string7, strA0t2, 0, false);
            spannableStringBuilder.setSpan(c44995LIq, iA08, strA0t2.length() + iA08, 33);
            FbTextView fbTextView8 = c45004LJc2.A0J;
            if (fbTextView8 != null) {
                fbTextView8.setText(spannableStringBuilder);
            }
            FbTextView fbTextView9 = c45004LJc2.A0J;
            if (fbTextView9 != null) {
                AbstractC36439HSu.A1E(fbTextView9);
            }
            FbTextView fbTextView10 = c45004LJc2.A0J;
            if (fbTextView10 != null) {
                fbTextView10.setHighlightColor(0);
            }
            FbTextView fbTextView11 = c45004LJc2.A0J;
            if (fbTextView11 != null) {
                String strA00 = AbstractC165597oP.A00(26);
                C37420HqL c37420HqL = new C37420HqL(fbTextView11);
                c37420HqL.A02 = true;
                c37420HqL.A00 = fbTextView11;
                c37420HqL.A01 = AnonymousClass001.A0t();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C37420HqL.A04 = -1;
                c37420HqL.A02 = false;
                FbTextView fbTextView12 = c45004LJc2.A0J;
                C24750yX.A0K(fbTextView12, strA00);
                C0AH.A0B(fbTextView12, c37420HqL);
            }
            C45004LJc.A01(c45004LJc2);
        }
        C45004LJc.A02(c45004LJc2);
        C45004LJc c45004LJc3 = c45156LTw.A0D;
        C24750yX.A0F(c45004LJc3);
        Bundle bundle2 = c45156LTw.A02;
        C24750yX.A0F(bundle2);
        String string8 = bundle2.getString("about_text");
        if (!AbstractC29281Ij.A09(string8)) {
            if (string8 == null) {
            }
            fbTextView = c45004LJc3.A0L;
            if (fbTextView != null) {
                fbTextView.setVisibility(i7);
            }
            if (string8 != null) {
                FbTextView fbTextView13 = c45004LJc3.A0L;
                if (fbTextView13 != null) {
                    fbTextView13.setText(string8);
                }
                C45004LJc.A01(c45004LJc3);
            }
            C45004LJc.A02(c45004LJc3);
            Bundle bundle3 = c45156LTw.A02;
            C24750yX.A0F(bundle3);
            c45156LTw.A0A = bundle3.getString("page_id");
            if (c45156LTw.A0B) {
                Bundle bundle4 = c45156LTw.A02;
                C24750yX.A0F(bundle4);
                ArrayList<String> stringArrayList2 = bundle4.getStringArrayList("phone_numbers");
                c45156LTw.A07 = (stringArrayList2 == null || stringArrayList2.isEmpty()) ? null : AbstractC44810L6p.A0t(stringArrayList2, 0);
                C45004LJc c45004LJc4 = c45156LTw.A0D;
                C24750yX.A0F(c45004LJc4);
                String str4 = c45156LTw.A07;
                if (AbstractC29281Ij.A09(str4)) {
                    str4 = null;
                } else {
                    i5 = 0;
                    if (str4 == null) {
                    }
                    moreInfoContactRow9 = c45004LJc4.A0D;
                    if (moreInfoContactRow9 != null) {
                        moreInfoContactRow9.setVisibility(i5);
                    }
                    if (str4 != null) {
                        MoreInfoContactRow moreInfoContactRow11 = c45004LJc4.A0D;
                        if (moreInfoContactRow11 != null) {
                            FbTextView fbTextView14 = moreInfoContactRow11.A02;
                            C24750yX.A0F(fbTextView14);
                            fbTextView14.setText(str4);
                            MoreInfoContactRow.A00(moreInfoContactRow11);
                        }
                        C45004LJc.A01(c45004LJc4);
                    }
                    Bundle bundle5 = c45156LTw.A02;
                    C24750yX.A0F(bundle5);
                    stringArrayList = bundle5.getStringArrayList("email_addresses");
                    if (stringArrayList == null) {
                        strA0t = null;
                        c45156LTw.A06 = strA0t;
                        C45004LJc c45004LJc5 = c45156LTw.A0D;
                        C24750yX.A0F(c45004LJc5);
                        str3 = c45156LTw.A06;
                        if (AbstractC29281Ij.A09(str3)) {
                            i6 = 0;
                            if (str3 == null) {
                            }
                            moreInfoContactRow10 = c45004LJc5.A06;
                            if (moreInfoContactRow10 != null) {
                                moreInfoContactRow10.setVisibility(i6);
                            }
                            if (str3 != null) {
                                MoreInfoContactRow moreInfoContactRow12 = c45004LJc5.A06;
                                if (moreInfoContactRow12 != null) {
                                    moreInfoContactRow12.A01(str3);
                                }
                                C45004LJc.A01(c45004LJc5);
                            }
                        } else {
                            str3 = null;
                        }
                        i6 = 8;
                        moreInfoContactRow10 = c45004LJc5.A06;
                        if (moreInfoContactRow10 != null) {
                        }
                        if (str3 != null) {
                        }
                    } else {
                        if (stringArrayList.contains("<<not-applicable>>")) {
                            stringArrayList.remove("<<not-applicable>>");
                        }
                        if (!stringArrayList.isEmpty()) {
                            strA0t = AbstractC44810L6p.A0t(stringArrayList, 0);
                        }
                        c45156LTw.A06 = strA0t;
                        C45004LJc c45004LJc52 = c45156LTw.A0D;
                        C24750yX.A0F(c45004LJc52);
                        str3 = c45156LTw.A06;
                        if (AbstractC29281Ij.A09(str3)) {
                        }
                        i6 = 8;
                        moreInfoContactRow10 = c45004LJc52.A06;
                        if (moreInfoContactRow10 != null) {
                        }
                        if (str3 != null) {
                        }
                    }
                }
                i5 = 8;
                moreInfoContactRow9 = c45004LJc4.A0D;
                if (moreInfoContactRow9 != null) {
                }
                if (str4 != null) {
                }
                Bundle bundle52 = c45156LTw.A02;
                C24750yX.A0F(bundle52);
                stringArrayList = bundle52.getStringArrayList("email_addresses");
                if (stringArrayList == null) {
                }
            }
            Bundle bundle6 = c45156LTw.A02;
            C24750yX.A0F(bundle6);
            c45156LTw.A09 = bundle6.getString("messenger_user_link");
            C45004LJc c45004LJc6 = c45156LTw.A0D;
            C24750yX.A0F(c45004LJc6);
            int i9 = c45156LTw.A09 != null ? 0 : 8;
            moreInfoContactRow = c45004LJc6.A08;
            if (moreInfoContactRow != null) {
                moreInfoContactRow.setVisibility(i9);
            }
            C45004LJc.A01(c45004LJc6);
            Bundle bundle7 = c45156LTw.A02;
            C24750yX.A0F(bundle7);
            string = bundle7.getString("messenger_responsiveness_text");
            C45004LJc c45004LJc7 = c45156LTw.A0D;
            C24750yX.A0F(c45004LJc7);
            if (string == null) {
                string = "";
            }
            moreInfoContactRow2 = c45004LJc7.A08;
            if (moreInfoContactRow2 != null) {
                moreInfoContactRow2.A01(string);
            }
            C45004LJc.A01(c45004LJc7);
            if (c45156LTw.A0B) {
                Bundle bundle8 = c45156LTw.A02;
                C24750yX.A0F(bundle8);
                c45156LTw.A08 = bundle8.getString("location_text");
                Bundle bundle9 = c45156LTw.A02;
                C24750yX.A0F(bundle9);
                c45156LTw.A00 = bundle9.getDouble(Location.LATITUDE);
                Bundle bundle10 = c45156LTw.A02;
                C24750yX.A0F(bundle10);
                double d = bundle10.getDouble("longitude");
                c45156LTw.A01 = d;
                if ((c45156LTw.A00 == 0.0d && d == 0.0d) || (str2 = c45156LTw.A08) == null || str2.length() == 0) {
                    c45156LTw.A08 = null;
                }
                C45004LJc c45004LJc8 = c45156LTw.A0D;
                C24750yX.A0F(c45004LJc8);
                String str5 = c45156LTw.A08;
                if (AbstractC29281Ij.A09(str5)) {
                    str5 = null;
                } else {
                    i4 = 0;
                    if (str5 == null) {
                    }
                    moreInfoContactRow8 = c45004LJc8.A07;
                    if (moreInfoContactRow8 != null) {
                        moreInfoContactRow8.setVisibility(i4);
                    }
                    if (str5 != null) {
                        MoreInfoContactRow moreInfoContactRow13 = c45004LJc8.A07;
                        if (moreInfoContactRow13 != null) {
                            moreInfoContactRow13.A01(str5);
                        }
                        C45004LJc.A01(c45004LJc8);
                    }
                }
                i4 = 8;
                moreInfoContactRow8 = c45004LJc8.A07;
                if (moreInfoContactRow8 != null) {
                }
                if (str5 != null) {
                }
            }
            Bundle bundle11 = c45156LTw.A02;
            C24750yX.A0F(bundle11);
            i = bundle11.getInt("num_reviews");
            Bundle bundle12 = c45156LTw.A02;
            C24750yX.A0F(bundle12);
            double d2 = bundle12.getDouble("average_rating");
            Bundle bundle13 = c45156LTw.A02;
            C24750yX.A0F(bundle13);
            String string9 = bundle13.getString(AbstractC22351AkC.A00(461));
            String str6 = "fbUserSession";
            C45004LJc c45004LJc9 = c45156LTw.A0D;
            if (i == 0) {
                C24750yX.A0F(c45004LJc9);
                if (c45156LTw.A0C == null) {
                    C24750yX.A0O(str6);
                } else {
                    FbTextView fbTextView15 = c45004LJc9.A0G;
                    if (fbTextView15 != null) {
                        fbTextView15.setVisibility(8);
                    }
                    BondiFiveStarRatingDisplay bondiFiveStarRatingDisplay2 = c45004LJc9.A05;
                    if (bondiFiveStarRatingDisplay2 != null) {
                        bondiFiveStarRatingDisplay2.setVisibility(0);
                    }
                    BondiFiveStarRatingDisplay bondiFiveStarRatingDisplay3 = c45004LJc9.A05;
                    if (bondiFiveStarRatingDisplay3 != null) {
                        Integer num = C0RG.A01;
                        C24750yX.A0G(num, 2);
                        int iRound = (int) Math.round(2.0d * d2);
                        BondiFiveStarRatingDisplayStar[] bondiFiveStarRatingDisplayStarArr = bondiFiveStarRatingDisplay3.A01;
                        str6 = "stars";
                        if (bondiFiveStarRatingDisplayStarArr != null) {
                            int length = bondiFiveStarRatingDisplayStarArr.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    Integer num2 = C0RG.A00;
                                    if (iRound <= i10 * 2) {
                                        num2 = C0RG.A0C;
                                    } else if (iRound == (i10 * 2) + 1) {
                                        num2 = num;
                                    }
                                    BondiFiveStarRatingDisplayStar[] bondiFiveStarRatingDisplayStarArr2 = bondiFiveStarRatingDisplay3.A01;
                                    if (bondiFiveStarRatingDisplayStarArr2 == null) {
                                        break;
                                    }
                                    BondiFiveStarRatingDisplayStar bondiFiveStarRatingDisplayStar = bondiFiveStarRatingDisplayStarArr2[i10];
                                    int iIntValue = num2.intValue();
                                    str = "starButton";
                                    if (iIntValue == 0) {
                                        glyphButton = bondiFiveStarRatingDisplayStar.A00;
                                        if (glyphButton == null) {
                                            break;
                                        }
                                        glyphButton.setVisibility(0);
                                        i2 = C01892.fb_ic_star_filled_20;
                                        glyphButton.setImageResource(i2);
                                        i10++;
                                    } else if (iIntValue == 1) {
                                        glyphButton = bondiFiveStarRatingDisplayStar.A00;
                                        if (glyphButton == null) {
                                            break;
                                        }
                                        glyphButton.setVisibility(0);
                                        i2 = C01892.fb_ic_star_half_filled_20;
                                        glyphButton.setImageResource(i2);
                                        i10++;
                                    } else {
                                        GlyphButton glyphButton3 = bondiFiveStarRatingDisplayStar.A00;
                                        if (glyphButton3 == null) {
                                            break;
                                        }
                                        glyphButton3.setVisibility(4);
                                        i10++;
                                    }
                                } else {
                                    AbstractC165637oT.A12(bondiFiveStarRatingDisplay3.getContext());
                                    str = "ratingDisplayText";
                                    String string10 = bondiFiveStarRatingDisplay3.getResources().getString(R.string._name_removed__res_0x7f140012, StringFormatUtil.formatStrLocaleSafe("%.1f", Double.valueOf(d2)), StringFormatUtil.formatStrLocaleSafe("%,d", Integer.valueOf(i)));
                                    C24750yX.A0C(string10);
                                    FbTextView fbTextView16 = bondiFiveStarRatingDisplay3.A00;
                                    if (fbTextView16 != null) {
                                        fbTextView16.setText(string10);
                                    }
                                }
                            }
                            C24750yX.A0O(str);
                        }
                        C24750yX.A0O(str6);
                    } else {
                        BondiFiveStarRatingDisplay bondiFiveStarRatingDisplay4 = c45004LJc9.A05;
                        if (bondiFiveStarRatingDisplay4 != null) {
                            FbTextView fbTextView17 = bondiFiveStarRatingDisplay4.A00;
                            if (fbTextView17 == null) {
                                str6 = "ratingDisplayText";
                                C24750yX.A0O(str6);
                            } else {
                                fbTextView17.setOnClickListener(null);
                                FbTextView fbTextView18 = bondiFiveStarRatingDisplay4.A00;
                                if (fbTextView18 == null) {
                                    str = "ratingDisplayText";
                                    C24750yX.A0O(str);
                                } else {
                                    AbstractC44815L6u.A0s(AbstractC93734aB.A0B(bondiFiveStarRatingDisplay4), fbTextView18);
                                }
                            }
                        }
                    }
                }
                throw C0RU.createAndThrow();
            }
            C24750yX.A0F(c45004LJc9);
            if (AbstractC29281Ij.A09(string9)) {
                string9 = null;
            }
            BondiFiveStarRatingDisplay bondiFiveStarRatingDisplay5 = c45004LJc9.A05;
            if (bondiFiveStarRatingDisplay5 != null) {
                bondiFiveStarRatingDisplay5.setVisibility(8);
            }
            FbTextView fbTextView19 = c45004LJc9.A0G;
            if (string9 != null) {
                if (fbTextView19 != null) {
                    fbTextView19.setVisibility(0);
                }
                FbTextView fbTextView20 = c45004LJc9.A0G;
                if (fbTextView20 != null) {
                    fbTextView20.setText(string9);
                }
            } else if (fbTextView19 != null) {
                fbTextView19.setVisibility(8);
            }
            C45004LJc.A01(c45004LJc9);
            Bundle bundle14 = c45156LTw.A02;
            C24750yX.A0F(bundle14);
            boolean z = bundle14.getBoolean("is_verified");
            C45004LJc c45004LJc10 = c45156LTw.A0D;
            C24750yX.A0F(c45004LJc10);
            int iA01 = AbstractC165627oS.A01(z ? 1 : 0);
            glyphButton2 = c45004LJc10.A0E;
            if (glyphButton2 != null) {
                glyphButton2.setVisibility(iA01);
            }
            C45004LJc.A02(c45004LJc10);
            Bundle bundle15 = c45156LTw.A02;
            C24750yX.A0F(bundle15);
            string2 = bundle15.getString("founded");
            c45004LJc = c45156LTw.A0D;
            C24750yX.A0F(c45004LJc);
            iA04 = AbstractC36437HSs.A04(AbstractC29281Ij.A09(string2) ? 1 : 0);
            fbTextView2 = c45004LJc.A0M;
            if (fbTextView2 != null) {
                fbTextView2.setVisibility(iA04);
            }
            if (iA04 != 8 && string2 != null) {
                String strA0f = C18O.A0f(c45004LJc.getContext(), string2, R.string._name_removed__res_0x7f140019);
                C24750yX.A0C(strA0f);
                fbTextView5 = c45004LJc.A0M;
                if (fbTextView5 != null) {
                    fbTextView5.setText(strA0f);
                }
                C45004LJc.A01(c45004LJc);
            }
            C45004LJc.A02(c45004LJc);
            C45004LJc c45004LJc11 = c45156LTw.A0D;
            C24750yX.A0F(c45004LJc11);
            View.OnClickListener onClickListener2 = c45156LTw.A0E;
            View.OnClickListener onClickListener3 = c45156LTw.A0G;
            View.OnClickListener onClickListener4 = c45156LTw.A0I;
            View.OnClickListener onClickListener5 = c45156LTw.A0F;
            View.OnClickListener onClickListener6 = c45156LTw.A0J;
            moreInfoContactRow3 = c45004LJc11.A0D;
            if (moreInfoContactRow3 != null) {
                moreInfoContactRow3.setOnClickListener(onClickListener4);
            }
            moreInfoContactRow4 = c45004LJc11.A08;
            if (moreInfoContactRow4 != null) {
                moreInfoContactRow4.setOnClickListener(onClickListener3);
            }
            moreInfoContactRow5 = c45004LJc11.A06;
            if (moreInfoContactRow5 != null) {
                moreInfoContactRow5.setOnClickListener(onClickListener2);
            }
            moreInfoContactRow6 = c45004LJc11.A07;
            if (moreInfoContactRow6 != null) {
                moreInfoContactRow6.setOnClickListener(onClickListener5);
            }
            bondiFiveStarRatingDisplay = c45004LJc11.A05;
            if (bondiFiveStarRatingDisplay != null) {
                bondiFiveStarRatingDisplay.setOnClickListener(onClickListener6);
            }
            Bundle bundle16 = c45156LTw.A02;
            C24750yX.A0F(bundle16);
            string3 = bundle16.getString("friended_followers_text");
            C45004LJc c45004LJc12 = c45156LTw.A0D;
            C24750yX.A0F(c45004LJc12);
            if (AbstractC29281Ij.A09(string3)) {
                i3 = 0;
                if (string3 == null) {
                }
                fbTextView3 = c45004LJc12.A0I;
                if (fbTextView3 != null) {
                    fbTextView3.setVisibility(i3);
                }
                if (string3 != null && (fbTextView4 = c45004LJc12.A0I) != null) {
                    fbTextView4.setText(string3);
                }
                C45004LJc.A02(c45004LJc12);
                Bundle bundle17 = c45156LTw.A02;
                C24750yX.A0F(bundle17);
                string4 = bundle17.getString("profile_picture_url");
                C45004LJc c45004LJc13 = c45156LTw.A0D;
                C24750yX.A0F(c45004LJc13);
                if (string4 != null) {
                    try {
                        Uri uriA04 = C0C4.A04(string4);
                        C53G c53gA0E = AbstractC165607oQ.A0E();
                        ((HTF) c53gA0E).A05 = C53V.A05;
                        C53F c53f = new C53F(c53gA0E);
                        CallerContext callerContextA0B = CallerContext.A0B(c45004LJc13.A0P);
                        FbImageView fbImageView = c45004LJc13.A0O;
                        C24750yX.A0K(fbImageView, AbstractC165597oP.A00(657));
                        AbstractC1286864n.A01(uriA04, fbImageView, c53f, callerContextA0B);
                    } catch (RuntimeException unused) {
                    }
                }
                Bundle bundle18 = c45156LTw.A02;
                C24750yX.A0F(bundle18);
                string5 = bundle18.getString("hours_text");
                C45004LJc c45004LJc14 = c45156LTw.A0D;
                C24750yX.A0F(c45004LJc14);
                if (string5 == null) {
                    string5 = "";
                }
                moreInfoContactRow7 = c45004LJc14.A0D;
                if (moreInfoContactRow7 != null) {
                    moreInfoContactRow7.A01(string5);
                }
                NQ3.A02(c45156LTw.A02, "offer_item");
            }
            string3 = null;
            i3 = 8;
            fbTextView3 = c45004LJc12.A0I;
            if (fbTextView3 != null) {
            }
            if (string3 != null) {
                fbTextView4.setText(string3);
            }
            C45004LJc.A02(c45004LJc12);
            Bundle bundle172 = c45156LTw.A02;
            C24750yX.A0F(bundle172);
            string4 = bundle172.getString("profile_picture_url");
            C45004LJc c45004LJc132 = c45156LTw.A0D;
            C24750yX.A0F(c45004LJc132);
            if (string4 != null) {
            }
            Bundle bundle182 = c45156LTw.A02;
            C24750yX.A0F(bundle182);
            string5 = bundle182.getString("hours_text");
            C45004LJc c45004LJc142 = c45156LTw.A0D;
            C24750yX.A0F(c45004LJc142);
            if (string5 == null) {
            }
            moreInfoContactRow7 = c45004LJc142.A0D;
            if (moreInfoContactRow7 != null) {
            }
            NQ3.A02(c45156LTw.A02, "offer_item");
        }
        string8 = null;
        i7 = 8;
        fbTextView = c45004LJc3.A0L;
        if (fbTextView != null) {
        }
        if (string8 != null) {
        }
        C45004LJc.A02(c45004LJc3);
        Bundle bundle32 = c45156LTw.A02;
        C24750yX.A0F(bundle32);
        c45156LTw.A0A = bundle32.getString("page_id");
        if (c45156LTw.A0B) {
        }
        Bundle bundle62 = c45156LTw.A02;
        C24750yX.A0F(bundle62);
        c45156LTw.A09 = bundle62.getString("messenger_user_link");
        C45004LJc c45004LJc62 = c45156LTw.A0D;
        C24750yX.A0F(c45004LJc62);
        if (c45156LTw.A09 != null) {
        }
        moreInfoContactRow = c45004LJc62.A08;
        if (moreInfoContactRow != null) {
        }
        C45004LJc.A01(c45004LJc62);
        Bundle bundle72 = c45156LTw.A02;
        C24750yX.A0F(bundle72);
        string = bundle72.getString("messenger_responsiveness_text");
        C45004LJc c45004LJc72 = c45156LTw.A0D;
        C24750yX.A0F(c45004LJc72);
        if (string == null) {
        }
        moreInfoContactRow2 = c45004LJc72.A08;
        if (moreInfoContactRow2 != null) {
        }
        C45004LJc.A01(c45004LJc72);
        if (c45156LTw.A0B) {
        }
        Bundle bundle112 = c45156LTw.A02;
        C24750yX.A0F(bundle112);
        i = bundle112.getInt("num_reviews");
        Bundle bundle122 = c45156LTw.A02;
        C24750yX.A0F(bundle122);
        double d22 = bundle122.getDouble("average_rating");
        Bundle bundle132 = c45156LTw.A02;
        C24750yX.A0F(bundle132);
        String string92 = bundle132.getString(AbstractC22351AkC.A00(461));
        String str62 = "fbUserSession";
        C45004LJc c45004LJc92 = c45156LTw.A0D;
        if (i == 0) {
        }
        C45004LJc.A01(c45004LJc92);
        Bundle bundle142 = c45156LTw.A02;
        C24750yX.A0F(bundle142);
        boolean z2 = bundle142.getBoolean("is_verified");
        C45004LJc c45004LJc102 = c45156LTw.A0D;
        C24750yX.A0F(c45004LJc102);
        int iA012 = AbstractC165627oS.A01(z2 ? 1 : 0);
        glyphButton2 = c45004LJc102.A0E;
        if (glyphButton2 != null) {
        }
        C45004LJc.A02(c45004LJc102);
        Bundle bundle152 = c45156LTw.A02;
        C24750yX.A0F(bundle152);
        string2 = bundle152.getString("founded");
        c45004LJc = c45156LTw.A0D;
        C24750yX.A0F(c45004LJc);
        iA04 = AbstractC36437HSs.A04(AbstractC29281Ij.A09(string2) ? 1 : 0);
        fbTextView2 = c45004LJc.A0M;
        if (fbTextView2 != null) {
        }
        if (iA04 != 8) {
            String strA0f2 = C18O.A0f(c45004LJc.getContext(), string2, R.string._name_removed__res_0x7f140019);
            C24750yX.A0C(strA0f2);
            fbTextView5 = c45004LJc.A0M;
            if (fbTextView5 != null) {
            }
            C45004LJc.A01(c45004LJc);
        }
        C45004LJc.A02(c45004LJc);
        C45004LJc c45004LJc112 = c45156LTw.A0D;
        C24750yX.A0F(c45004LJc112);
        View.OnClickListener onClickListener22 = c45156LTw.A0E;
        View.OnClickListener onClickListener32 = c45156LTw.A0G;
        View.OnClickListener onClickListener42 = c45156LTw.A0I;
        View.OnClickListener onClickListener52 = c45156LTw.A0F;
        View.OnClickListener onClickListener62 = c45156LTw.A0J;
        moreInfoContactRow3 = c45004LJc112.A0D;
        if (moreInfoContactRow3 != null) {
        }
        moreInfoContactRow4 = c45004LJc112.A08;
        if (moreInfoContactRow4 != null) {
        }
        moreInfoContactRow5 = c45004LJc112.A06;
        if (moreInfoContactRow5 != null) {
        }
        moreInfoContactRow6 = c45004LJc112.A07;
        if (moreInfoContactRow6 != null) {
        }
        bondiFiveStarRatingDisplay = c45004LJc112.A05;
        if (bondiFiveStarRatingDisplay != null) {
        }
        Bundle bundle162 = c45156LTw.A02;
        C24750yX.A0F(bundle162);
        string3 = bundle162.getString("friended_followers_text");
        C45004LJc c45004LJc122 = c45156LTw.A0D;
        C24750yX.A0F(c45004LJc122);
        if (AbstractC29281Ij.A09(string3)) {
        }
        i3 = 8;
        fbTextView3 = c45004LJc122.A0I;
        if (fbTextView3 != null) {
        }
        if (string3 != null) {
        }
        C45004LJc.A02(c45004LJc122);
        Bundle bundle1722 = c45156LTw.A02;
        C24750yX.A0F(bundle1722);
        string4 = bundle1722.getString("profile_picture_url");
        C45004LJc c45004LJc1322 = c45156LTw.A0D;
        C24750yX.A0F(c45004LJc1322);
        if (string4 != null) {
        }
        Bundle bundle1822 = c45156LTw.A02;
        C24750yX.A0F(bundle1822);
        string5 = bundle1822.getString("hours_text");
        C45004LJc c45004LJc1422 = c45156LTw.A0D;
        C24750yX.A0F(c45004LJc1422);
        if (string5 == null) {
        }
        moreInfoContactRow7 = c45004LJc1422.A0D;
        if (moreInfoContactRow7 != null) {
        }
        NQ3.A02(c45156LTw.A02, "offer_item");
    }

    @Override // p000X.C09Z
    public Dialog A0y(Bundle bundle) throws Resources.NotFoundException {
        Context context = getContext();
        if (context == null) {
            return super.A0y(bundle);
        }
        this.A0C = C18P.A0L(this);
        C45004LJc c45004LJc = new C45004LJc(context);
        c45004LJc.A0Q = new View[0];
        c45004LJc.A0P = "MoreInfoView";
        AbstractC44810L6p.A1I(AbstractC272018e.A07(context, 65552));
        Context context2 = c45004LJc.getContext();
        View.inflate(context2, C01932._name_removed__res_0x7f1e0462, c45004LJc);
        c45004LJc.A0D = (MoreInfoContactRow) c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b057c);
        c45004LJc.A08 = (MoreInfoContactRow) c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b057b);
        c45004LJc.A06 = (MoreInfoContactRow) c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b0578);
        c45004LJc.A07 = (MoreInfoContactRow) c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b057a);
        MoreInfoContactRow moreInfoContactRow = (MoreInfoContactRow) c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b0fbe);
        c45004LJc.A09 = moreInfoContactRow;
        if (moreInfoContactRow != null) {
            moreInfoContactRow.A01("");
        }
        MoreInfoContactRow moreInfoContactRow2 = (MoreInfoContactRow) c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b0fbf);
        c45004LJc.A0A = moreInfoContactRow2;
        if (moreInfoContactRow2 != null) {
            moreInfoContactRow2.A01("");
        }
        MoreInfoContactRow moreInfoContactRow3 = (MoreInfoContactRow) c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b0fc0);
        c45004LJc.A0B = moreInfoContactRow3;
        if (moreInfoContactRow3 != null) {
            moreInfoContactRow3.A01("");
        }
        MoreInfoContactRow moreInfoContactRow4 = (MoreInfoContactRow) c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b0fc1);
        c45004LJc.A0C = moreInfoContactRow4;
        if (moreInfoContactRow4 != null) {
            moreInfoContactRow4.A01("");
        }
        c45004LJc.A05 = (BondiFiveStarRatingDisplay) c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b02a1);
        c45004LJc.A0N = AbstractC44813L6s.A0P(c45004LJc, R.id._name_removed__res_0x7f0b029b);
        c45004LJc.A0L = AbstractC44813L6s.A0P(c45004LJc, R.id._name_removed__res_0x7f0b0295);
        c45004LJc.A0G = AbstractC44813L6s.A0P(c45004LJc, R.id._name_removed__res_0x7f0b0298);
        c45004LJc.A0E = (GlyphButton) c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b0299);
        c45004LJc.A0M = AbstractC44813L6s.A0P(c45004LJc, R.id._name_removed__res_0x7f0b0294);
        c45004LJc.A0I = AbstractC44813L6s.A0P(c45004LJc, R.id._name_removed__res_0x7f0b02a2);
        c45004LJc.A0O = (FbImageView) c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b029a);
        c45004LJc.A0F = AbstractC44813L6s.A0P(c45004LJc, R.id._name_removed__res_0x7f0b0297);
        c45004LJc.A00 = c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b02a8);
        c45004LJc.A0J = AbstractC44813L6s.A0P(c45004LJc, R.id._name_removed__res_0x7f0b02a3);
        c45004LJc.A02 = c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b0342);
        c45004LJc.A01 = c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b0296);
        c45004LJc.A0K = AbstractC44813L6s.A0P(c45004LJc, R.id._name_removed__res_0x7f0b02a7);
        c45004LJc.A04 = c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b02a6);
        c45004LJc.A03 = c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b02a5);
        c45004LJc.A0Q = new View[]{c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b1233), c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b1236), c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b1234), c45004LJc.requireViewById(R.id._name_removed__res_0x7f0b1235)};
        MoreInfoContactRow moreInfoContactRow5 = c45004LJc.A0D;
        if (moreInfoContactRow5 != null) {
            GlyphButton glyphButton = moreInfoContactRow5.A01;
            C24750yX.A0F(glyphButton);
            glyphButton.setImageResource(C01892.__static_fb_ic_phone_filled_24);
        }
        MoreInfoContactRow moreInfoContactRow6 = c45004LJc.A08;
        if (moreInfoContactRow6 != null) {
            GlyphButton glyphButton2 = moreInfoContactRow6.A01;
            C24750yX.A0F(glyphButton2);
            glyphButton2.setImageResource(C01892.fb_ic_app_messenger_filled_24);
        }
        MoreInfoContactRow moreInfoContactRow7 = c45004LJc.A06;
        if (moreInfoContactRow7 != null) {
            GlyphButton glyphButton3 = moreInfoContactRow7.A01;
            C24750yX.A0F(glyphButton3);
            glyphButton3.setImageResource(C01892.fb_ic_envelope_filled_24);
        }
        MoreInfoContactRow moreInfoContactRow8 = c45004LJc.A07;
        if (moreInfoContactRow8 != null) {
            GlyphButton glyphButton4 = moreInfoContactRow8.A01;
            C24750yX.A0F(glyphButton4);
            glyphButton4.setImageResource(C01892.fb_ic_pin_filled_24);
        }
        MoreInfoContactRow moreInfoContactRow9 = c45004LJc.A08;
        if (moreInfoContactRow9 != null) {
            FbTextView fbTextView = moreInfoContactRow9.A02;
            C24750yX.A0F(fbTextView);
            fbTextView.setText(R.string._name_removed__res_0x7f14001e);
            MoreInfoContactRow.A00(moreInfoContactRow9);
        }
        MoreInfoContactRow moreInfoContactRow10 = c45004LJc.A06;
        if (moreInfoContactRow10 != null) {
            FbTextView fbTextView2 = moreInfoContactRow10.A02;
            C24750yX.A0F(fbTextView2);
            fbTextView2.setText(R.string._name_removed__res_0x7f14001d);
            MoreInfoContactRow.A00(moreInfoContactRow10);
        }
        MoreInfoContactRow moreInfoContactRow11 = c45004LJc.A07;
        if (moreInfoContactRow11 != null) {
            FbTextView fbTextView3 = moreInfoContactRow11.A02;
            C24750yX.A0F(fbTextView3);
            fbTextView3.setText(R.string._name_removed__res_0x7f14001a);
            MoreInfoContactRow.A00(moreInfoContactRow11);
        }
        FbTextView fbTextView4 = c45004LJc.A0F;
        if (fbTextView4 != null) {
            fbTextView4.setFocusable(true);
        }
        FbTextView fbTextView5 = c45004LJc.A0H;
        if (fbTextView5 != null) {
            fbTextView5.setFocusable(true);
        }
        FbTextView fbTextView6 = c45004LJc.A0F;
        if (fbTextView6 != null) {
            fbTextView6.setAccessibilityHeading(true);
        }
        FbTextView fbTextView7 = c45004LJc.A0H;
        if (fbTextView7 != null) {
            fbTextView7.setAccessibilityHeading(true);
        }
        C45004LJc.A02(c45004LJc);
        FbTextView fbTextView8 = c45004LJc.A0N;
        if (fbTextView8 != null) {
            C24750yX.A0C(context2);
            AbstractC44815L6u.A0s(context2, fbTextView8);
        }
        FbTextView fbTextView9 = c45004LJc.A0G;
        if (fbTextView9 != null) {
            C24750yX.A0C(context2);
            AbstractC44812L6r.A1L(fbTextView9, AbstractC36437HSs.A0e(context2));
        }
        FbTextView fbTextView10 = c45004LJc.A0I;
        if (fbTextView10 != null) {
            C24750yX.A0C(context2);
            AbstractC44812L6r.A1L(fbTextView10, AbstractC36437HSs.A0e(context2));
        }
        View viewA0M = AbstractC36436HSr.A0M(c45004LJc, R.id._name_removed__res_0x7f0b02aa);
        C24750yX.A0C(context2);
        C41601rw c41601rw = new C41601rw(context2, null);
        EnumC41571rt enumC41571rt = EnumC41571rt.A0f;
        AbstractC165617oR.A11(viewA0M, c41601rw.A00(enumC41571rt));
        FbTextView fbTextViewA0P = AbstractC44813L6s.A0P(c45004LJc, R.id._name_removed__res_0x7f0b02a0);
        c45004LJc.A0H = fbTextViewA0P;
        if (fbTextViewA0P != null) {
            AbstractC44815L6u.A0s(context2, fbTextViewA0P);
        }
        AbstractC165617oR.A11(AbstractC36436HSr.A0M(c45004LJc, R.id._name_removed__res_0x7f0b02a9), new C41601rw(context2, null).A00(enumC41571rt));
        FbTextView fbTextView11 = c45004LJc.A0F;
        if (fbTextView11 != null) {
            AbstractC44815L6u.A0s(context2, fbTextView11);
        }
        FbTextView fbTextView12 = c45004LJc.A0L;
        if (fbTextView12 != null) {
            AbstractC44815L6u.A0s(context2, fbTextView12);
        }
        FbTextView fbTextView13 = c45004LJc.A0M;
        if (fbTextView13 != null) {
            AbstractC44815L6u.A0s(context2, fbTextView13);
        }
        View view = c45004LJc.A00;
        if (view != null) {
            AbstractC165617oR.A11(view, new C41601rw(context2, null).A00(enumC41571rt));
        }
        FbTextView fbTextView14 = c45004LJc.A0J;
        if (fbTextView14 != null) {
            AbstractC44812L6r.A1L(fbTextView14, new C41601rw(context2, null));
        }
        FbTextView fbTextView15 = c45004LJc.A0K;
        if (fbTextView15 != null) {
            AbstractC44815L6u.A0s(context2, fbTextView15);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0D = c45004LJc;
        A05(this);
        String strA0x = AbstractC22354AkF.A0x(this, R.string._name_removed__res_0x7f14002b);
        C45004LJc c45004LJc2 = this.A0D;
        C24750yX.A0F(c45004LJc2);
        DialogC37023HhI dialogC37023HhIA11 = A11(c45004LJc2, strA0x, false);
        return dialogC37023HhIA11 == null ? super.A0y(bundle) : dialogC37023HhIA11;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        OZQ ozq = this.A05;
        if (ozq != null) {
            ozq.Bex(MJR.A1c, C0RG.A01);
        }
    }

    @Override // p000X.LL9, androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1684993871);
        super.onPause();
        A0z();
        C0DX.A08(607400540, iA02);
    }
}
