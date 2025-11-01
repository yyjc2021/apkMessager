package com.meta.metaai.coreux.richresponse.inlineentity;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.util.LruCache;
import android.util.TypedValue;
import p000X.AbstractC08010Dg;
import p000X.AbstractC11090Sv;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36438HSt;
import p000X.AbstractC40254J6r;
import p000X.AbstractC41987JtI;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0Es;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C29005Dkv;
import p000X.C37076Hi9;
import p000X.C37087HiK;
import p000X.C37183Hk1;
import p000X.C39703ItV;
import p000X.C41767JnC;
import p000X.C43299Kch;
import p000X.C7MY;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44491KxY;
import p000X.InterfaceC44640Kzz;
import p000X.JAT;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class RichResponseCitationInlineEntitySpanHandler implements InterfaceC44491KxY {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Context A04;
    public LruCache A05;
    public AnonymousClass473 A06;
    public InterfaceC44640Kzz A07;

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(RichResponseCitationInlineEntitySpanHandler richResponseCitationInlineEntitySpanHandler, C7MY c7my, InterfaceC09350Kg interfaceC09350Kg) {
        C29005Dkv c29005Dkv;
        String str;
        int i;
        String string;
        if (C29005Dkv.A01(8, interfaceC09350Kg)) {
            c29005Dkv = (C29005Dkv) interfaceC09350Kg;
            int i2 = c29005Dkv.A01;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29005Dkv.A01 = i2 - Integer.MIN_VALUE;
            } else {
                c29005Dkv = new C29005Dkv(richResponseCitationInlineEntitySpanHandler, interfaceC09350Kg, 8);
            }
        }
        Object objA03 = c29005Dkv.A04;
        C0AY c0ay = C0AY.A02;
        int i3 = c29005Dkv.A01;
        Bitmap bitmapCreateScaledBitmap = null;
        if (i3 == 0) {
            C0AX.A01(objA03);
            JAT jat = c7my.A00;
            str = jat.A02;
            i = jat.A00;
            if (str == null || str.length() == 0) {
                return null;
            }
            Context context = richResponseCitationInlineEntitySpanHandler.A04;
            c29005Dkv.A02 = richResponseCitationInlineEntitySpanHandler;
            c29005Dkv.A03 = str;
            c29005Dkv.A00 = i;
            c29005Dkv.A01 = 1;
            C41767JnC c41767JnC = jat.A01;
            objA03 = null;
            if (c41767JnC != null) {
                String strA00 = C41767JnC.A00(c41767JnC);
                Uri uriA04 = null;
                if (strA00 != null) {
                    try {
                        uriA04 = C0C4.A04(strA00);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                if (uriA04 != null && (string = uriA04.toString()) != null && (objA03 = AbstractC41987JtI.A03(context, string, c29005Dkv, AbstractC08010Dg.A01.A08())) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            i = c29005Dkv.A00;
            str = (String) c29005Dkv.A03;
            richResponseCitationInlineEntitySpanHandler = (RichResponseCitationInlineEntitySpanHandler) c29005Dkv.A02;
            C0AX.A01(objA03);
        }
        Bitmap bitmap = (Bitmap) objA03;
        if (bitmap != null) {
            Context context2 = richResponseCitationInlineEntitySpanHandler.A04;
            int iApplyDimension = (int) TypedValue.applyDimension(1, 10.0f, C18O.A08(context2));
            int iA0A = AbstractC36438HSt.A0A(context2, 10.0f, 1);
            AbstractC11090Sv.A00(bitmap);
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iApplyDimension, iA0A, true);
        }
        LruCache lruCache = richResponseCitationInlineEntitySpanHandler.A05;
        Object obj = lruCache.get(AbstractC22352AkD.A0k(i));
        if (obj != null) {
            return obj;
        }
        C37087HiK c37087HiK = new C37087HiK(richResponseCitationInlineEntitySpanHandler.A04, bitmapCreateScaledBitmap, str, richResponseCitationInlineEntitySpanHandler.A02, richResponseCitationInlineEntitySpanHandler.A00, richResponseCitationInlineEntitySpanHandler.A03);
        c37087HiK.setBounds(0, 0, (int) c37087HiK.A01(), (int) c37087HiK.A00());
        lruCache.put(AbstractC22352AkD.A0k(i), c37087HiK);
        return c37087HiK;
    }

    private final void A01(Drawable drawable, SpannableStringBuilder spannableStringBuilder, C7MY c7my, int i, int i2, int i3) {
        if (drawable != null) {
            int i4 = this.A01;
            C37183Hk1 c37183Hk1 = new C37183Hk1(drawable);
            c37183Hk1.A00 = i4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            spannableStringBuilder.setSpan(c37183Hk1, i, i2, i3);
            InterfaceC44640Kzz interfaceC44640Kzz = this.A07;
            AnonymousClass473 anonymousClass473 = this.A06;
            C24750yX.A0J(c7my, anonymousClass473);
            C39703ItV c39703ItV = new C39703ItV();
            c39703ItV.A01 = interfaceC44640Kzz;
            c39703ItV.A02 = c7my;
            c39703ItV.A00 = anonymousClass473;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            spannableStringBuilder.setSpan(c39703ItV, i, i2, i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A02(SpannableStringBuilder spannableStringBuilder, C7MY c7my, InterfaceC09350Kg interfaceC09350Kg, int i, int i2, int i3) {
        C43299Kch c43299Kch;
        String string;
        RichResponseCitationInlineEntitySpanHandler richResponseCitationInlineEntitySpanHandler;
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        C7MY c7my2 = c7my;
        int i4 = i;
        int i5 = i2;
        int i6 = i3;
        if (interfaceC09350Kg instanceof C43299Kch) {
            c43299Kch = (C43299Kch) interfaceC09350Kg;
            if (c43299Kch.f2492$t == 0) {
                int i7 = c43299Kch.A03;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    c43299Kch.A03 = i7 - Integer.MIN_VALUE;
                } else {
                    c43299Kch = new C43299Kch(this, interfaceC09350Kg, 0);
                }
            }
        }
        Object objA00 = c43299Kch.A07;
        C0AY c0ay = C0AY.A02;
        int i8 = c43299Kch.A03;
        if (i8 == 0) {
            C0AX.A01(objA00);
            C41767JnC c41767JnC = c7my.A00.A01;
            if (c41767JnC != null) {
                String strA00 = C41767JnC.A00(c41767JnC);
                Uri uriA04 = null;
                if (strA00 != null) {
                    try {
                        uriA04 = C0C4.A04(strA00);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                if (uriA04 != null && (string = uriA04.toString()) != null && string.length() != 0) {
                    c43299Kch.A04 = this;
                    c43299Kch.A05 = spannableStringBuilder;
                    c43299Kch.A06 = c7my;
                    c43299Kch.A00 = i;
                    c43299Kch.A01 = i5;
                    c43299Kch.A02 = i6;
                    c43299Kch.A03 = 1;
                    objA00 = A00(this, c7my, c43299Kch);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    richResponseCitationInlineEntitySpanHandler = this;
                }
            }
            return C0Es.A00;
        }
        if (i8 != 1) {
            throw AnonymousClass001.A0N();
        }
        i6 = c43299Kch.A02;
        i5 = c43299Kch.A01;
        i4 = c43299Kch.A00;
        c7my2 = (C7MY) c43299Kch.A06;
        spannableStringBuilder2 = (SpannableStringBuilder) c43299Kch.A05;
        richResponseCitationInlineEntitySpanHandler = (RichResponseCitationInlineEntitySpanHandler) c43299Kch.A04;
        C0AX.A01(objA00);
        richResponseCitationInlineEntitySpanHandler.A01((Drawable) objA00, spannableStringBuilder2, c7my2, i4, i5, i6);
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC44491KxY
    public /* bridge */ /* synthetic */ Object BPo(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC40254J6r abstractC40254J6r, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        return A02(spannableStringBuilder, (C7MY) abstractC40254J6r, interfaceC09350Kg, i, i2, 17);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        if (r0.length() != 0) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC44491KxY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void BQK(SpannableStringBuilder spannableStringBuilder, AbstractC40254J6r abstractC40254J6r, int i, int i2) {
        LruCache lruCache;
        Integer numValueOf;
        int iApplyDimension;
        float fApplyDimension;
        Drawable drawable;
        Drawable drawable2;
        C37076Hi9 c37076Hi9;
        String strA00;
        C7MY c7my = (C7MY) abstractC40254J6r;
        C18P.A1I(spannableStringBuilder, c7my);
        JAT jat = c7my.A00;
        String str = jat.A02;
        if (str == null || str.length() == 0) {
            int i3 = jat.A00;
            lruCache = this.A05;
            numValueOf = Integer.valueOf(i3);
            Drawable drawable3 = (Drawable) lruCache.get(numValueOf);
            drawable = drawable3;
            if (drawable3 == null) {
                Context context = this.A04;
                C37076Hi9 c37076Hi92 = new C37076Hi9(context, String.valueOf(i3), this.A02, this.A00);
                iApplyDimension = (int) TypedValue.applyDimension(1, 20.0f, C18O.A08(context));
                fApplyDimension = TypedValue.applyDimension(1, 20.0f, C18O.A08(context));
                c37076Hi9 = c37076Hi92;
                c37076Hi9.setBounds(0, 0, iApplyDimension, (int) fApplyDimension);
                lruCache.put(numValueOf, c37076Hi9);
                drawable = c37076Hi9;
            }
            drawable2 = drawable;
        } else {
            C41767JnC c41767JnC = jat.A01;
            drawable2 = null;
            if (c41767JnC != null && (strA00 = C41767JnC.A00(c41767JnC)) != null) {
                try {
                    Uri uriA04 = C0C4.A04(strA00);
                    if (uriA04 != null) {
                        String string = uriA04.toString();
                        if (string != null) {
                        }
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
            }
            JAT jat2 = c7my.A00;
            String str2 = jat2.A02;
            int i4 = jat2.A00;
            if (str2 == null || str2.length() == 0) {
                drawable = null;
            } else {
                lruCache = this.A05;
                numValueOf = Integer.valueOf(i4);
                Drawable drawable4 = (Drawable) lruCache.get(numValueOf);
                drawable = drawable4;
                if (drawable4 == null) {
                    C37087HiK c37087HiK = new C37087HiK(this.A04, null, str2, this.A02, this.A00, this.A03);
                    iApplyDimension = (int) c37087HiK.A01();
                    fApplyDimension = c37087HiK.A00();
                    c37076Hi9 = c37087HiK;
                    c37076Hi9.setBounds(0, 0, iApplyDimension, (int) fApplyDimension);
                    lruCache.put(numValueOf, c37076Hi9);
                    drawable = c37076Hi9;
                }
            }
            drawable2 = drawable;
        }
        A01(drawable2, spannableStringBuilder, c7my, i, i2, 17);
    }
}
