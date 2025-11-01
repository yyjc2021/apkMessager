package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dxb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29742Dxb extends C0RQ implements Function1 {
    public final /* synthetic */ Function1 $measureChild;
    public final /* synthetic */ C2JG $measureVersion;
    public final /* synthetic */ Function0 $onRefresh;
    public final /* synthetic */ List $onScrollListeners;
    public final /* synthetic */ C873844v $recyclerEventsController;
    public final /* synthetic */ C49352Fl $this_SplitBindersMountBehavior;
    public final /* synthetic */ C52202Sz this$0;
    public final /* synthetic */ E62 $onBeforeLayoutListener = null;
    public final /* synthetic */ E61 $onAfterLayoutListener = null;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29742Dxb(C49352Fl c49352Fl, C2JG c2jg, C52202Sz c52202Sz, C873844v c873844v, List list, Function0 function0, Function1 function1) {
        super(1);
        this.$this_SplitBindersMountBehavior = c49352Fl;
        this.this$0 = c52202Sz;
        this.$measureChild = function1;
        this.$measureVersion = c2jg;
        this.$onRefresh = function0;
        this.$onScrollListeners = list;
        this.$recyclerEventsController = c873844v;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C49412Fr c49412Fr = (C49412Fr) obj;
        C24750yX.A0G(c49412Fr, 0);
        c49412Fr.A01 = true;
        C49352Fl c49352Fl = this.$this_SplitBindersMountBehavior;
        C52202Sz c52202Sz = this.this$0;
        c49352Fl.A00 = c52202Sz.A0G;
        Function1 function1 = this.$measureChild;
        try {
            AbstractC22353AkE.A1R(c49412Fr, "recycler-decorations");
            C22476AmG.A02(c49412Fr, c52202Sz, function1, new Object[]{c52202Sz.A0F, function1}, 11);
            c49412Fr.A00 = null;
            C2JG c2jg = this.$measureVersion;
            C52202Sz c52202Sz2 = this.this$0;
            C49352Fl c49352Fl2 = this.$this_SplitBindersMountBehavior;
            try {
                AbstractC22353AkE.A1R(c49412Fr, "recycler-equivalent-mount");
                Object objA00 = c2jg.A00();
                Boolean boolValueOf = Boolean.valueOf(c52202Sz2.A0H);
                Boolean boolValueOf2 = Boolean.valueOf(c52202Sz2.A0K);
                Integer numValueOf = Integer.valueOf(c52202Sz2.A02);
                Integer numValueOf2 = Integer.valueOf(c52202Sz2.A07);
                Integer numValueOf3 = Integer.valueOf(c52202Sz2.A06);
                Integer numValueOf4 = Integer.valueOf(c52202Sz2.A00);
                Boolean boolValueOf3 = Boolean.valueOf(c52202Sz2.A0J);
                Boolean boolValueOf4 = Boolean.valueOf(c52202Sz2.A0L);
                Boolean boolValueOf5 = Boolean.valueOf(c52202Sz2.A0R);
                Integer numValueOf5 = Integer.valueOf(c52202Sz2.A01);
                Integer num = c52202Sz2.A0E;
                Integer numValueOf6 = Integer.valueOf(c52202Sz2.A05);
                C4FK c4fk = c52202Sz2.A09;
                C22476AmG.A02(c49412Fr, c52202Sz2, c49352Fl2, new Object[]{objA00, boolValueOf, boolValueOf2, numValueOf, numValueOf2, numValueOf3, numValueOf4, boolValueOf3, 0, boolValueOf4, boolValueOf5, numValueOf5, num, numValueOf6, c4fk != null ? c4fk.getClass() : null}, 12);
                c49412Fr.A00 = null;
                try {
                    AbstractC22353AkE.A1R(c49412Fr, "recycler-before-layout");
                    AbstractC22355AkG.A1U(c49412Fr, null, new Object[]{null}, 34);
                    c49412Fr.A00 = null;
                    try {
                        AbstractC22353AkE.A1R(c49412Fr, "recycler-after-layout");
                        AbstractC22355AkG.A1U(c49412Fr, null, new Object[]{null}, 35);
                        c49412Fr.A00 = null;
                        C52202Sz c52202Sz3 = this.this$0;
                        try {
                            AbstractC22353AkE.A1R(c49412Fr, "recycler-binder");
                            AbstractC22355AkG.A1U(c49412Fr, c52202Sz3, new Object[]{c52202Sz3.A0C}, 36);
                            c49412Fr.A00 = null;
                            C52202Sz c52202Sz4 = this.this$0;
                            Function0 function0 = this.$onRefresh;
                            List list = this.$onScrollListeners;
                            C873844v c873844v = this.$recyclerEventsController;
                            try {
                                AbstractC22353AkE.A1R(c49412Fr, "recycler-equivalent-bind");
                                c49412Fr.A02(new E49(1, function0, c873844v, c52202Sz4, list), new Object[]{new Object()});
                                c49412Fr.A00 = null;
                                return C0Es.A00;
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }
}
