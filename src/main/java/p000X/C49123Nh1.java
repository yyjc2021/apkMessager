package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebResourceRequest;
import com.facebook.orca.R;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nh1, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49123Nh1 implements InterfaceC50583Oaz, InterfaceC50582Oay {
    public OZQ A00;
    public C47665MmB A01;
    public InterfaceC50561OYr A02;
    public Integer A03;
    public Set A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public N0Q A08;

    /* JADX WARN: Removed duplicated region for block: B:110:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0241 A[LOOP:2: B:115:0x0238->B:117:0x0241, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00(LVK lvk, String str) {
        boolean z;
        boolean zDisjoint;
        List listA0t;
        Iterator it;
        AbstractC45006LJm abstractC45006LJm;
        String host;
        InterfaceC50561OYr interfaceC50561OYr;
        Intent intent;
        InterfaceC50561OYr interfaceC50561OYr2;
        C48408N3o c48408N3o;
        Intent intent2;
        InterfaceC50561OYr interfaceC50561OYr3 = this.A02;
        if (interfaceC50561OYr3 == null || (intent2 = interfaceC50561OYr3.getIntent()) == null) {
            z = false;
        } else {
            z = false;
            if (intent2.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_SAFE_BROWSING_ENABLED", false) || intent2.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_ADVANCED_SAFE_BROWSING_ENABLED", false)) {
                z = true;
            }
        }
        if (z) {
            Integer num = this.A03;
            if (num != null) {
                zDisjoint = AbstractC36437HSs.A1b(C18O.A1W(C0RG.A00, num));
            } else {
                C47665MmB c47665MmB = this.A01;
                Set set = this.A04;
                C24750yX.A0G(str, 0);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                Uri uriA0C = AbstractC44812L6r.A0C(str);
                if (uriA0C == null || uriA0C.getScheme() == null) {
                    hashSetA0x = AnonymousClass001.A0x();
                } else {
                    String host2 = uriA0C.getHost();
                    String strA04 = host2 != null ? C24750yX.A04(host2) : null;
                    if (strA04 == null) {
                        strA04 = "";
                    }
                    String path = uriA0C.getPath();
                    String strA042 = path != null ? C24750yX.A04(path) : "";
                    if (C24750yX.A0W("www.", 1, strA04)) {
                        strA04 = AbstractC93734aB.A18(strA04, AbstractC18130li.A08(strA04, "www.", 0, false) + 4);
                    }
                    List listA0x = AbstractC93744aC.A0x(strA042, "/", 0);
                    if (listA0x.isEmpty()) {
                        listA0t = C17700kr.A00;
                        String[] strArrA1b = C18N.A1b(listA0t, 0);
                        List listA1H = AbstractC16250gj.A1H(Arrays.copyOf(strArrA1b, strArrA1b.length));
                        HashSet hashSetA0x2 = AnonymousClass001.A0x();
                        StringBuilder sbA0o = AnonymousClass001.A0o("");
                        it = listA1H.iterator();
                        while (it.hasNext()) {
                        }
                        hashSetA0x.addAll(hashSetA0x2);
                        HashSet hashSetA0x3 = AnonymousClass001.A0x();
                        while (AbstractC18130li.A08(strA04, ".", 0, false) != -1) {
                        }
                        hashSetA0x.addAll(hashSetA0x3);
                    } else {
                        ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                        while (listIteratorA0z.hasPrevious()) {
                            if (C18P.A09(listIteratorA0z) != 0) {
                                listA0t = C18P.A0t(listA0x, listIteratorA0z);
                                break;
                            }
                        }
                        listA0t = C17700kr.A00;
                        String[] strArrA1b2 = C18N.A1b(listA0t, 0);
                        List listA1H2 = AbstractC16250gj.A1H(Arrays.copyOf(strArrA1b2, strArrA1b2.length));
                        HashSet hashSetA0x22 = AnonymousClass001.A0x();
                        StringBuilder sbA0o2 = AnonymousClass001.A0o("");
                        it = listA1H2.iterator();
                        while (it.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(it);
                            if (!C24750yX.areEqual(strA0h, "")) {
                                sbA0o2.append("/");
                                sbA0o2.append(strA0h);
                                hashSetA0x22.add(AnonymousClass001.A0Z(sbA0o2, strA04, AnonymousClass001.A0k()));
                            }
                        }
                        hashSetA0x.addAll(hashSetA0x22);
                        HashSet hashSetA0x32 = AnonymousClass001.A0x();
                        while (AbstractC18130li.A08(strA04, ".", 0, false) != -1) {
                            hashSetA0x32.add(strA04);
                            strA04 = AbstractC93734aB.A18(strA04, AbstractC18130li.A08(strA04, ".", 0, false) + 1);
                        }
                        hashSetA0x.addAll(hashSetA0x32);
                    }
                }
                if (Collections.disjoint(hashSetA0x, c47665MmB.A00) && set != null && !set.isEmpty()) {
                    zDisjoint = Collections.disjoint(hashSetA0x, set);
                }
            }
            if (!zDisjoint) {
                if (this.A07 && (interfaceC50561OYr2 = this.A02) != null && this.A00 != null && (c48408N3o = ((LLK) interfaceC50561OYr2).A0f) != null && c48408N3o.A0g) {
                    c48408N3o.A0l = true;
                }
                InterfaceC50561OYr interfaceC50561OYr4 = this.A02;
                C06D.A02(interfaceC50561OYr4);
                N0Q n0q = this.A08;
                if (n0q == null) {
                    Context contextA03 = lvk.A03();
                    interfaceC50561OYr4.getClass();
                    boolean z2 = this.A06 && (interfaceC50561OYr = this.A02) != null && (intent = interfaceC50561OYr.getIntent()) != null && (intent.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_SAFE_BROWSING_ENABLED", false) || intent.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_ADVANCED_SAFE_BROWSING_ENABLED", false));
                    C47903MqD c47903MqD = new C47903MqD(this, lvk);
                    C24750yX.A0G(str, 1);
                    n0q = new N0Q();
                    n0q.A00 = contextA03;
                    n0q.A03 = interfaceC50561OYr4;
                    n0q.A01 = c47903MqD;
                    n0q.A04 = str;
                    if (z2) {
                        C48219MwE c48219MwE = AbstractC47481Miq.A00;
                        Intent intent3 = interfaceC50561OYr4.getIntent();
                        if (intent3 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        n0q.A02 = c48219MwE.A00(intent3);
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A08 = n0q;
                }
                C24750yX.A0G(str, 0);
                n0q.A04 = str;
                InterfaceC50561OYr interfaceC50561OYr5 = n0q.A03;
                LVK lvkBKL = interfaceC50561OYr5.BKL();
                if (lvkBKL == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                lvkBKL.A05().setImportantForAccessibility(4);
                Intent intent4 = interfaceC50561OYr5.getIntent();
                if (intent4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                boolean booleanExtra = intent4.getBooleanExtra(ECE.A00(273), false);
                Intent intent5 = interfaceC50561OYr5.getIntent();
                if (intent5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                boolean booleanExtra2 = intent5.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_ADVANCED_SAFE_BROWSING_ENABLED", false);
                LLH llh = new LLH();
                llh.A00 = n0q;
                llh.A02 = booleanExtra;
                llh.A01 = booleanExtra2;
                C0X0 childFragmentManager = interfaceC50561OYr5.getChildFragmentManager();
                if (childFragmentManager == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C0A7 c0a7A0F = ECF.A0F(childFragmentManager);
                c0a7A0F.A0X(LLH.__redex_internal_original_name);
                c0a7A0F.A0P(llh, R.id._name_removed__res_0x7f0b1896);
                c0a7A0F.A06();
                LVK lvkBKL2 = interfaceC50561OYr5.BKL();
                C24750yX.A0F(lvkBKL2);
                lvkBKL2.A0a = true;
                LVK lvkBKL3 = interfaceC50561OYr5.BKL();
                C24750yX.A0F(lvkBKL3);
                String str2 = n0q.A04;
                lvkBKL3.A0P = str2;
                LLK llk = (LLK) interfaceC50561OYr5;
                OZ4 oz4 = llk.A0X;
                if (oz4 != null) {
                    oz4.Ccp(str2);
                } else {
                    Context context = n0q.A00;
                    if (context != null) {
                        LVK lvkBKL4 = interfaceC50561OYr5.BKL();
                        C24750yX.A0F(lvkBKL4);
                        lvkBKL4.A0a = false;
                        MTN mtn = llk.A0T;
                        mtn.getClass();
                        String string = context.getString(R.string._name_removed__res_0x7f14013b);
                        LVK lvkBKL5 = mtn.A02.BKL();
                        if ((lvkBKL5 == null || !lvkBKL5.A0a) && (abstractC45006LJm = mtn.A01) != null) {
                            abstractC45006LJm.A01(string);
                        }
                        LVK lvkBKL6 = interfaceC50561OYr5.BKL();
                        C24750yX.A0F(lvkBKL6);
                        lvkBKL6.A0a = true;
                        MTN mtn2 = llk.A0T;
                        C24750yX.A0F(mtn2);
                        if (mtn2.A01 != null) {
                            MTN mtn3 = llk.A0T;
                            C24750yX.A0F(mtn3);
                            AbstractC45006LJm abstractC45006LJm2 = mtn3.A01;
                            C24750yX.A0K(abstractC45006LJm2, "null cannot be cast to non-null type com.facebook.browser.lite.chrome.container.base.AbstractBrowserLiteChrome");
                            String str3 = n0q.A04;
                            String str4 = "";
                            if (str3 != null) {
                                Uri uriA0D = AbstractC44812L6r.A0D(str3);
                                if (uriA0D != null) {
                                    host = uriA0D.getHost();
                                    if (host != null) {
                                    }
                                } else {
                                    host = "";
                                }
                                str4 = host;
                            }
                            abstractC45006LJm2.A02(str4, false);
                        }
                    }
                }
                interfaceC50561OYr5.D5f(8);
                OY1 oy1 = n0q.A02;
                if (oy1 == null) {
                    return true;
                }
                String str5 = n0q.A04;
                C24750yX.A0F(str5);
                oy1.Bhl(str5);
                return true;
            }
        }
        return false;
    }

    @Override // p000X.OW1
    public void destroy() {
        InterfaceC50561OYr interfaceC50561OYr;
        if (!this.A06 || (interfaceC50561OYr = this.A02) == null || interfaceC50561OYr.BKL() == null || !interfaceC50561OYr.BKL().A0a) {
            return;
        }
        LVK lvkBKL = interfaceC50561OYr.BKL();
        String str = lvkBKL.A0a ? lvkBKL.A0P : null;
        if (interfaceC50561OYr.getIntent() != null) {
            OY1 oy1A00 = AbstractC47481Miq.A00.A00(interfaceC50561OYr.getIntent());
            if (str == null) {
                str = "";
            }
            oy1A00.Bhm(str);
        }
    }

    @Override // p000X.InterfaceC50582Oay
    public void doUpdateVisitedHistory(LVK lvk, String str, boolean z) {
    }

    @Override // p000X.InterfaceC50583Oaz
    public void newWebViewCreated(LVK lvk) {
    }

    @Override // p000X.InterfaceC50583Oaz
    public void onDomLoaded(LVK lvk) {
    }

    @Override // p000X.OW1
    public void onExtensionCreated(Context context, Intent intent, View view, InterfaceC50561OYr interfaceC50561OYr, InterfaceC50550OYb interfaceC50550OYb, OZ4 oz4) {
    }

    @Override // p000X.InterfaceC50583Oaz
    public void onFirstContentfulPaint(LVK lvk, long j) {
    }

    @Override // p000X.InterfaceC50583Oaz
    public void onLargestContentfulPaint(LVK lvk, long j) {
    }

    @Override // p000X.InterfaceC50583Oaz
    public void onLoadExternalUrl(LVK lvk, String str) {
    }

    @Override // p000X.InterfaceC50582Oay
    public void onPageFinished(LVK lvk, String str) {
    }

    @Override // p000X.InterfaceC50583Oaz
    public void onPageInteractive(LVK lvk, long j) {
    }

    @Override // p000X.InterfaceC50582Oay
    public void onPageStart(String str) {
        this.A05 = false;
    }

    @Override // p000X.InterfaceC50583Oaz
    public void onTouchEvent(View view, MotionEvent motionEvent) {
    }

    @Override // p000X.InterfaceC50582Oay
    public void onUrlMayChange(String str) {
    }

    @Override // p000X.InterfaceC50583Oaz
    public boolean shouldInterceptLoadUrl(LVK lvk, String str) {
        return A00(lvk, str);
    }

    @Override // p000X.InterfaceC50582Oay
    public void shouldInterceptRequestInternal(LVK lvk, WebResourceRequest webResourceRequest) {
    }

    @Override // p000X.InterfaceC50582Oay
    public boolean shouldInterceptShouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2) {
        if (this.A05) {
            return false;
        }
        return A00(lvk, str);
    }

    @Override // p000X.InterfaceC50582Oay
    public void shouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2) {
    }

    @Override // p000X.InterfaceC50583Oaz
    public void webViewPopped(LVK lvk) {
    }
}
