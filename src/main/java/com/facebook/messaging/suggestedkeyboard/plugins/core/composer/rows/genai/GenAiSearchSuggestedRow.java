package com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.genai;

import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C146606sq;
import p000X.C18N;
import p000X.C273418w;
import p000X.C42018Jtu;
import p000X.C59167TjV;
import p000X.C59234Tkd;
import p000X.C59237Tkg;

/* loaded from: classes11.dex */
public final class GenAiSearchSuggestedRow {
    public int A00;
    public ViewGroup A01;
    public ViewStub A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public ThreadKey A07;
    public C59234Tkd A08;
    public C59237Tkg A09;
    public MigColorScheme A0A;
    public C59167TjV A0B;
    public FbTextView A0C;
    public FbTextView A0D;
    public C42018Jtu A0E;
    public Capabilities A0F;
    public Integer A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(GenAiSearchSuggestedRow genAiSearchSuggestedRow) throws Resources.NotFoundException {
        C42018Jtu c42018Jtu;
        if (genAiSearchSuggestedRow.A0F != null) {
            C146606sq c146606sq = (C146606sq) C273418w.A0D(genAiSearchSuggestedRow.A05);
            Capabilities capabilities = genAiSearchSuggestedRow.A0F;
            if (capabilities == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            genAiSearchSuggestedRow.A0I = c146606sq.A05(genAiSearchSuggestedRow.A07, capabilities);
            C42018Jtu c42018Jtu2 = genAiSearchSuggestedRow.A0E;
            C146606sq c146606sq2 = (C146606sq) C273418w.A0D(genAiSearchSuggestedRow.A05);
            Capabilities capabilities2 = genAiSearchSuggestedRow.A0F;
            if (capabilities2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (c146606sq2.A06(genAiSearchSuggestedRow.A07, capabilities2)) {
                ?? r1 = C18N.A1X(C146606sq.A00((C146606sq) C273418w.A0D(genAiSearchSuggestedRow.A05)), 36319566307278269L) ? 1 : 0;
                c42018Jtu2.A0T = AbstractC93754aD.A1U(r1, c42018Jtu2.A0S ? 1 : 0);
                c42018Jtu2.A0S = r1;
            }
        } else {
            genAiSearchSuggestedRow.A0I = false;
        }
        if (genAiSearchSuggestedRow.A0I) {
            A02(genAiSearchSuggestedRow, true);
            c42018Jtu = genAiSearchSuggestedRow.A0E;
            c42018Jtu.A0R = false;
        } else {
            A02(genAiSearchSuggestedRow, false);
            c42018Jtu = genAiSearchSuggestedRow.A0E;
            c42018Jtu.A0R = true;
            c42018Jtu.A0H.A03();
        }
        if (!genAiSearchSuggestedRow.A0H || c42018Jtu.A0U) {
            return;
        }
        c42018Jtu.A07();
    }

    public static final void A01(GenAiSearchSuggestedRow genAiSearchSuggestedRow, Integer num) {
        if (genAiSearchSuggestedRow.A0G == num || !genAiSearchSuggestedRow.A0I) {
            return;
        }
        genAiSearchSuggestedRow.A0G = num;
        FbTextView fbTextView = genAiSearchSuggestedRow.A0D;
        fbTextView.setVisibility(num == C0RG.A00 ? 8 : 0);
        Integer num2 = genAiSearchSuggestedRow.A0G;
        Integer num3 = C0RG.A0C;
        MigColorScheme migColorScheme = genAiSearchSuggestedRow.A0A;
        fbTextView.setTextColor(num2 == num3 ? migColorScheme.B7L() : migColorScheme.BCT());
    }

    public static final void A02(GenAiSearchSuggestedRow genAiSearchSuggestedRow, boolean z) {
        genAiSearchSuggestedRow.A01.setVisibility(z ? 0 : 8);
        genAiSearchSuggestedRow.A02.setVisibility(z ? 0 : 8);
    }
}
