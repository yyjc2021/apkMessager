package p000X;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6pJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144736pJ extends AbstractC89334Eq {
    public ImmutableMap A00;
    public int A01;
    public int A02;
    public final int A03;
    public final C52082Sn A04;
    public final C4B1 A05;
    public final Function1 A06;
    public final Function1 A07;
    public final Function1 A08;

    public /* synthetic */ C144736pJ(C52082Sn c52082Sn, int i) {
        Function1 function1 = AbstractC144746pK.A01;
        Function1 function12 = AbstractC144746pK.A02;
        Function1 function13 = AbstractC144746pK.A00;
        C24750yX.A0G(c52082Sn, 1);
        C24750yX.A0G(function1, 3);
        C24750yX.A0G(function12, 4);
        C24750yX.A0G(function13, 5);
        this.A04 = c52082Sn;
        this.A03 = i;
        this.A06 = function1;
        this.A08 = function12;
        this.A07 = function13;
        this.A05 = new HashMultimap();
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        C24750yX.A0C(immutableMap);
        this.A00 = immutableMap;
    }

    public static final C9HO A00(RecyclerView recyclerView, C144736pJ c144736pJ, int i) {
        View viewA17;
        Resources resources;
        Configuration configuration;
        if (i < 0) {
            return null;
        }
        Integer numValueOf = (recyclerView == null || (resources = recyclerView.getResources()) == null || (configuration = resources.getConfiguration()) == null) ? null : Integer.valueOf(configuration.orientation);
        if (numValueOf != null) {
            int i2 = c144736pJ.A01;
            int iIntValue = numValueOf.intValue();
            if (iIntValue != i2) {
                c144736pJ.A01 = iIntValue;
                c144736pJ.A02 = 0;
            }
        }
        c144736pJ.A02 = Math.max(c144736pJ.A02, recyclerView != null ? recyclerView.getHeight() : 0);
        if (recyclerView != null) {
            try {
                AbstractC882949k abstractC882949k = recyclerView.A0K;
                if (abstractC882949k != null && (viewA17 = abstractC882949k.A17(i + c144736pJ.A03)) != null) {
                    return new C9HO(c144736pJ.A02, viewA17.getBottom(), viewA17.getTop());
                }
            } catch (NullPointerException e) {
                C18P.A0O().softReport("GradientThemeOffsetTracker", "Failed to find view", e);
                return null;
            }
        }
        return null;
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        C24750yX.A0G(recyclerView, 0);
        for (C170757y8 c170757y8 : this.A05.values()) {
            if (c170757y8 == null) {
                C24750yX.A0F(c170757y8);
            }
            C9HO c9hoA00 = A00(recyclerView, this, c170757y8.A00);
            if (c9hoA00 != null) {
                C170637xv.A01(c170757y8.A01.A00, c9hoA00);
            }
        }
    }
}
